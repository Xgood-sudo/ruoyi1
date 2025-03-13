package com.neuhis.his.push;

import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONUtil;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.domain.BizApi;
import com.neuhis.his.domain.BizApiFieldMapping;
import com.neuhis.his.domain.entity.LogPushRecord;
import com.neuhis.his.domain.entity.VpMessageRecord;
import com.neuhis.his.service.*;
import com.neuhis.his.service.impl.LicenseServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

@Service
@Slf4j
public class OracleSlaveDataAutoPushService {

    @Autowired
    WebApiService webApiService;

    @Autowired
    OracleSlaveDataService vpComPatientinfoService;

    // Robin 2024-7-3
    @Autowired
    Db1DataService db1DataService;
    @Autowired
    Db2DataService db2DataService;

    @Autowired
    IBizApiService bizApiService;

    @Autowired
    IBizApiFieldMappingService bizApiFieldMappingService;

    @Autowired
    ILogPushRecordService logPushRecordService;

    @Resource(name = "His")
    VpMessageRecordService vpMessageRecordService;
    @Resource(name = "db1")
    VpMessageRecordService db1vpMessageRecordService;
    @Resource(name = "db2")
    VpMessageRecordService db2vpMessageRecordService;
    @Resource(name = "db3")
    VpMessageRecordService db3vpMessageRecordService;
    @Resource(name = "winlis")
    VpMessageRecordService dbWinlisVpMessageRecordService;
    @Resource(name = "pacs")
    VpMessageRecordService dbPacsVpMessageRecordService;

    private String url;

    public void pushData(String apicode) {

        BizApi bizApiParam = new BizApi();
//        bizApiParam.setSystemCode("GJCRBJC");
        bizApiParam.setApiCode(apicode);
        bizApiParam.setValidFlag(1);
        bizApiParam.setIsAutoPush(1);
        //查询接口信息
        List<BizApi> bizApiList = bizApiService.selectBizApiList(bizApiParam);
        //检查license Robin 2024-7-24
        if(bizApiList.size()>0) {
            url = LicenseServiceImpl.checkLicense(bizApiList.get(0).getSystemCode());
            if (url.equals("")) {
                //记录推送日志到Mysql ning_j 20240701
                LogPushRecord logPushRecord = new LogPushRecord();
                logPushRecord.setPushRalationId("0000000000");//关联信息ID
                logPushRecord.setClinicNo(bizApiList.get(0).getApiCode());
                logPushRecord.setPushStatus(2);//推送状态
                logPushRecord.setPushMsg("");//推送消息
                logPushRecord.setReturnMsg("平台没有使用权限或权限到期，请授权后使用");//返回消息
                logPushRecord.setPushTime(new Date());//推送时间
                logPushRecordService.insertLogPushRecord(logPushRecord);
            }
            BizApi bizApi = null;
            for (int i = 0; i < bizApiList.size(); i++) {
                bizApi = bizApiList.get(i);


                //查询需要推送的数据
                List<Map<String, Object>> mapList;

                // Robin 2024-7-3
                //fan-linlin 2024-07-04
                if ("1".equals(bizApi.getDb()))
                    mapList = this.db1DataService.execQuery(bizApi.getApiSql());
                else if ("2".equals(bizApi.getDb()))
                    mapList = this.db2DataService.execQuery(bizApi.getApiSql());
                else
                    mapList = vpComPatientinfoService.execQuery(bizApi.getApiSql());

                //查询字段映射关系
                List<BizApiFieldMapping> fieldMappingList = bizApiFieldMappingService.selectBizApiFieldMappingListByApiCode(bizApi.getApiCode());
                //处理映射关系默认值
                fieldMappingList.stream().forEach(obj -> {
                    if (StringUtils.isBlank(obj.getDbColumnType())) {
                        obj.setDbColumnType("string");
                    }
                    if (StringUtils.isBlank(obj.getDbColumn())) {
                        obj.setDbColumn(obj.getFieldCode());
                    }
                });
                for (int j = 0; j < mapList.size(); j++) {
                    Map<String, Object> dataMap = mapList.get(j);
                    if (!dataMap.containsKey("R_MSG_ID") || !dataMap.containsKey("R_ERROR_NUM")) {
                        log.error("视图中缺少R_MSG_ID或R_ERROR_NUM字段");
                        break;
                    }
                    //生成JSON报文未按照顺序生成 fan-linlin 20240626
//                Map<String, Object> jsonMap = new HashMap<>();
                    Map<String, Object> jsonMap = new LinkedHashMap();
                    for (int k = 0; k < fieldMappingList.size(); k++) {
                        BizApiFieldMapping bizApiFieldMapping = fieldMappingList.get(k);
                        getKeyValueByMapping(dataMap, bizApiFieldMapping, jsonMap);
                    }
                    //值为空的时候，转换成的JSON节点属性消失问题 fan-linlin 20240626
//                AjaxResult ajaxResult = webApiService.pushData(JSONUtil.toJsonStr(jsonMap), bizApi);
                    AjaxResult ajaxResult = webApiService.pushData(url, JSONUtil.toJsonStr(JSONUtil.parseObj(jsonMap, false)), bizApi);
                    if (ajaxResult.isSuccess()) {
                        VpMessageRecord vpMessageRecord = new VpMessageRecord();
                        if (Objects.isNull(dataMap.get("R_MSG_ID"))) {
                            vpMessageRecord.setInsert(true);
                        } else {
                            vpMessageRecord.setInsert(false);
                        }
                        vpMessageRecord.setMsgId(dataMap.get(bizApi.getApiPkColumn()).toString());
                        vpMessageRecord.setTableName(bizApi.getApiTableName());
                        vpMessageRecord.setPushStatus(1);
                        vpMessageRecord.setPushMsg(Objects.isNull(ajaxResult.get("msg")) ? "" : ajaxResult.get("msg").toString());
                        vpMessageRecord.setOperDate(new Date());

                        // Robin 2024-7-5
                        if ("1".equals(bizApi.getDb()))
                            db1vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                        else if ("2".equals(bizApi.getDb()))
                            db2vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                        else if ("3".equals(bizApi.getDb()))
                            db3vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                        else if (DataSourceType.WINLIS.name().equals(bizApi.getDb()))
                            dbWinlisVpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                        else if (DataSourceType.PACS.name().equals(bizApi.getDb()))
                            dbPacsVpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                        else
                            vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);

                        //记录推送日志到Mysql ning_j 20240701
//                    LogPushRecord logPushRecord = new LogPushRecord();
//                    logPushRecord.setPushRalationId(dataMap.get(bizApi.getApiPkColumn()).toString());//关联信息ID
//                    logPushRecord.setClinicNo(bizApi.getApiCode());
//                    logPushRecord.setPushStatus(1);//推送状态
//                    logPushRecord.setPushMsg(JSONUtil.toJsonStr(JSONUtil.parseObj(jsonMap, false)));//推送消息
//                    logPushRecord.setReturnMsg(JSONUtil.toJsonStr(ajaxResult));//返回消息
//                    logPushRecord.setPushTime(new Date());//推送时间
//                    logPushRecordService.insertLogPushRecord(logPushRecord);

                    } else {
                        VpMessageRecord vpMessageRecord = new VpMessageRecord();
                        if (Objects.isNull(dataMap.get("R_MSG_ID"))) {
                            vpMessageRecord.setInsert(true);
                        } else {
                            vpMessageRecord.setInsert(false);
                        }
                        vpMessageRecord.setMsgId(dataMap.get(bizApi.getApiPkColumn()).toString());
                        vpMessageRecord.setTableName(bizApi.getApiTableName());
                        vpMessageRecord.setPushStatus(2);
                        vpMessageRecord.setPushMsg(Objects.isNull(ajaxResult.get("msg")) ? "" : ajaxResult.get("msg").toString());
                        //string转int报错 ning_j 20240702
                        //vpMessageRecord.setErrorNum(Objects.isNull(dataMap.get("R_ERROR_NUM"))?1:(int)dataMap.get("R_ERROR_NUM")+1);
                        vpMessageRecord.setErrorNum(Objects.isNull(dataMap.get("R_ERROR_NUM")) ? 1 : Integer.parseInt(dataMap.get("R_ERROR_NUM").toString()) + 1);
                        vpMessageRecord.setOperDate(new Date());
                        // Robin 2024-7-5
                        if ("1".equals(bizApi.getDb()))
                            db1vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                        else if ("2".equals(bizApi.getDb()))
                            db2vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                        else
                            vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                        //记录推送日志到Mysql ning_j 20240701
                        LogPushRecord logPushRecord = new LogPushRecord();
                        logPushRecord.setPushRalationId(dataMap.get(bizApi.getApiPkColumn()).toString());//关联信息ID
                        logPushRecord.setClinicNo(bizApi.getApiCode());
                        logPushRecord.setPushStatus(2);//推送状态
                        logPushRecord.setPushMsg(JSONUtil.toJsonStr(JSONUtil.parseObj(jsonMap, false)));//推送消息
                        logPushRecord.setReturnMsg(JSONUtil.toJsonStr(ajaxResult));//返回消息
                        logPushRecord.setPushTime(new Date());//推送时间
                        logPushRecordService.insertLogPushRecord(logPushRecord);
                    }
                }
            }
        }
    }

    public void pushDataByCompareId(String apicode) {

        BizApi bizApiParam = new BizApi();
//        bizApiParam.setSystemCode("GJCRBJC");
        bizApiParam.setApiCode(apicode);
        bizApiParam.setValidFlag(1);
        bizApiParam.setIsAutoPush(1);
        //查询接口信息
        List<BizApi> bizApiList = bizApiService.selectBizApiList(bizApiParam);
        List<BizApi> bizApiList1 = null;
        List<Map<String, Object>> map = null;
        String PatientId = null;
        if (bizApiList.size() > 0) {
            bizApiParam = new BizApi();
            bizApiParam.setSystemCode(bizApiList.get(0).getSystemCode());
            bizApiList1 = bizApiService.selectBizApiList(bizApiParam);
            for (BizApi bz : bizApiList1) {
                if (bz.getIsRelatedMasterTable().equals("0") && bizApiList.get(0).getIsRelatedMasterTable().equals("1")) {
                    if ("1".equals(bz.getDb()))
                        map = this.db1DataService.execQuery(bz.getApiSql());
                    else if ("2".equals(bz.getDb()))
                        map = this.db2DataService.execQuery(bz.getApiSql());
                    else
                        map = vpComPatientinfoService.execQuery(bz.getApiSql());
                }
            }
            if (map != null) {
                for (int k = 0; k < map.size(); k++) {
                    Map<String, Object> Map = map.get(k);
                    PatientId += Map.get("COMPARE_ID").toString() + ",";
                }
            }
        }

        BizApi bizApi = null;
        for (int i = 0; i < bizApiList.size(); i++) {
            bizApi = bizApiList.get(i);
            //查询需要推送的数据
            List<Map<String, Object>> mapList;

            // Robin 2024-7-3
            //fan-linlin 2024-07-04
            if ("1".equals(bizApi.getDb()))
                mapList = this.db1DataService.execQuery(bizApi.getApiSql());
            else if ("2".equals(bizApi.getDb()))
                mapList = this.db2DataService.execQuery(bizApi.getApiSql());
            else
                mapList = vpComPatientinfoService.execQuery(bizApi.getApiSql());

            //查询字段映射关系
            List<BizApiFieldMapping> fieldMappingList = bizApiFieldMappingService.selectBizApiFieldMappingListByApiCode(bizApi.getApiCode());
            //处理映射关系默认值
            fieldMappingList.stream().forEach(obj -> {
                if (StringUtils.isBlank(obj.getDbColumnType())) {
                    obj.setDbColumnType("string");
                }
                if (StringUtils.isBlank(obj.getDbColumn())) {
                    obj.setDbColumn(obj.getFieldCode());
                }
            });
            for (int j = 0; j < mapList.size(); j++) {
                Map<String, Object> dataMap = mapList.get(j);
                if (!dataMap.containsKey("R_MSG_ID") || !dataMap.containsKey("R_ERROR_NUM")) {
                    log.error("视图中缺少R_MSG_ID或R_ERROR_NUM字段");
                    break;
                }
                if (!PatientId.contains(dataMap.get("COMPARE_ID").toString())) {
                    continue;
                }
                //生成JSON报文未按照顺序生成 fan-linlin 20240626
//                Map<String, Object> jsonMap = new HashMap<>();
                Map<String, Object> jsonMap = new LinkedHashMap();
                for (int k = 0; k < fieldMappingList.size(); k++) {
                    BizApiFieldMapping bizApiFieldMapping = fieldMappingList.get(k);
                    getKeyValueByMapping(dataMap, bizApiFieldMapping, jsonMap);
                }
                //值为空的时候，转换成的JSON节点属性消失问题 fan-linlin 20240626
//                AjaxResult ajaxResult = webApiService.pushData(JSONUtil.toJsonStr(jsonMap), bizApi);
                AjaxResult ajaxResult = webApiService.pushData(url,JSONUtil.toJsonStr(JSONUtil.parseObj(jsonMap, false)), bizApi);
                if (ajaxResult.isSuccess()) {
                    VpMessageRecord vpMessageRecord = new VpMessageRecord();
                    if (Objects.isNull(dataMap.get("R_MSG_ID"))) {
                        vpMessageRecord.setInsert(true);
                    } else {
                        vpMessageRecord.setInsert(false);
                    }
                    vpMessageRecord.setMsgId(dataMap.get(bizApi.getApiPkColumn()).toString());
                    vpMessageRecord.setTableName(bizApi.getApiTableName());
                    vpMessageRecord.setPushStatus(1);
                    vpMessageRecord.setPushMsg(Objects.isNull(ajaxResult.get("msg")) ? "" : ajaxResult.get("msg").toString());
                    vpMessageRecord.setOperDate(new Date());

                    // Robin 2024-7-5
                    if ("1".equals(bizApi.getDb()))
                        db1vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                    else if ("2".equals(bizApi.getDb()))
                        db2vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                    else
                        vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);

                    //记录推送日志到Mysql ning_j 20240701
//                    LogPushRecord logPushRecord = new LogPushRecord();
//                    logPushRecord.setPushRalationId(dataMap.get(bizApi.getApiPkColumn()).toString());//关联信息ID
//                    logPushRecord.setClinicNo(bizApi.getApiCode());
//                    logPushRecord.setPushStatus(1);//推送状态
//                    logPushRecord.setPushMsg(JSONUtil.toJsonStr(JSONUtil.parseObj(jsonMap, false)));//推送消息
//                    logPushRecord.setReturnMsg(Objects.isNull(ajaxResult.get("msg")) ? "" : ajaxResult.get("msg").toString());//返回消息
//                    logPushRecord.setPushTime(new Date());//推送时间
//                    logPushRecordService.insertLogPushRecord(logPushRecord);

                } else {
                    VpMessageRecord vpMessageRecord = new VpMessageRecord();
                    if (Objects.isNull(dataMap.get("R_MSG_ID"))) {
                        vpMessageRecord.setInsert(true);
                    } else {
                        vpMessageRecord.setInsert(false);
                    }
                    vpMessageRecord.setMsgId(dataMap.get(bizApi.getApiPkColumn()).toString());
                    vpMessageRecord.setTableName(bizApi.getApiTableName());
                    vpMessageRecord.setPushStatus(2);
                    vpMessageRecord.setPushMsg(Objects.isNull(ajaxResult.get("msg")) ? "" : ajaxResult.get("msg").toString());
                    //string转int报错 ning_j 20240702
                    //vpMessageRecord.setErrorNum(Objects.isNull(dataMap.get("R_ERROR_NUM"))?1:(int)dataMap.get("R_ERROR_NUM")+1);
                    vpMessageRecord.setErrorNum(Objects.isNull(dataMap.get("R_ERROR_NUM")) ? 1 : Integer.parseInt(dataMap.get("R_ERROR_NUM").toString()) + 1);
                    vpMessageRecord.setOperDate(new Date());
                    // Robin 2024-7-5
                    if ("1".equals(bizApi.getDb()))
                        db1vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                    else if ("2".equals(bizApi.getDb()))
                        db2vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                    else
                        vpMessageRecordService.insertOrUpdateByPrimaryKey(vpMessageRecord);
                    //记录推送日志到Mysql ning_j 20240701
                    LogPushRecord logPushRecord = new LogPushRecord();
                    logPushRecord.setPushRalationId(dataMap.get(bizApi.getApiPkColumn()).toString());//关联信息ID
                    logPushRecord.setClinicNo(bizApi.getApiCode());
                    logPushRecord.setPushStatus(2);//推送状态
                    logPushRecord.setPushMsg(JSONUtil.toJsonStr(JSONUtil.parseObj(jsonMap, false)));//推送消息
                    logPushRecord.setReturnMsg(Objects.isNull(ajaxResult.get("msg")) ? "" : ajaxResult.get("msg").toString());//返回消息
                    logPushRecord.setPushTime(new Date());//推送时间
                    logPushRecordService.insertLogPushRecord(logPushRecord);
                }
            }
        }
    }

    private String getKeyValueByMapping(Map<String, Object> dataMap, BizApiFieldMapping fieldMapping, Map<String, Object> jsonMap) {
        StringBuilder stringBuilder = new StringBuilder();
        //值为空的时候，转换成的JSON节点属性消失问题，以及空值报错问题 fan-linlin 20240626
        if (dataMap.get(fieldMapping.getDbColumn().toUpperCase()) != null) {
            switch (fieldMapping.getDbColumnType().toLowerCase()) {
                case "string":
                    jsonMap.put(fieldMapping.getFieldCode(), dataMap.get(fieldMapping.getDbColumn().toUpperCase()).toString());
                    break;
                case "int":
                    jsonMap.put(fieldMapping.getFieldCode(), String.valueOf((int) dataMap.get(fieldMapping.getDbColumn().toUpperCase())));
                    break;
                case "date":
                    jsonMap.put(fieldMapping.getFieldCode(), DateUtil.format((Date) dataMap.get(fieldMapping.getDbColumn().toUpperCase()), "yyyy-MM-dd"));
                    break;
                case "datetime":
                    jsonMap.put(fieldMapping.getFieldCode(), DateUtil.format((Date) dataMap.get(fieldMapping.getDbColumn().toUpperCase()), "yyyy-MM-dd HH:mm:ss"));
                    break;
                default:
                    jsonMap.put(fieldMapping.getFieldCode(), dataMap.get(fieldMapping.getDbColumn().toUpperCase()).toString());
                    break;
            }
        } else {
            jsonMap.put(fieldMapping.getFieldCode(), null);
        }
        return stringBuilder.toString();
    }

    public int LogsTimerDel(String tableName, String colName, String days) {

        int r = db1vpMessageRecordService.LogsTimerDel(tableName, colName, days);
        r = db2vpMessageRecordService.LogsTimerDel(tableName, colName, days);
        r = vpMessageRecordService.LogsTimerDel(tableName, colName, days);
        return r;
    }
}

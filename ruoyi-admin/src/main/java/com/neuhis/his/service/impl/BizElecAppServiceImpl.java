package com.neuhis.his.service.impl;

import java.math.BigDecimal;
import java.util.*;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.extra.pinyin.PinyinUtil;
import com.neuhis.his.domain.entity.his.*;
import com.neuhis.his.service.his.*;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.BizElecAppMapper;
import com.neuhis.his.domain.entity.BizElecApp;
import com.ruoyi.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

/**
 * 电子申请单Service业务层处理
 * 
 * @author zhangbin
 * @date 2024-05-27
 */
@Service
public class BizElecAppServiceImpl implements IBizElecAppService 
{
    @Autowired
    BizElecAppMapper bizElecAppMapper;

    @Autowired
    IComDictionaryService comDictionaryService;

    //物价项目
    @Autowired
    IFinComUndruginfoService finComUndruginfoService;

    //组套服务
    @Autowired
    IFinComUndrugztinfoService finComUndrugztinfoService;

    //电子申请单类型
    @Autowired
    IMetOrdeApplyTypeService metOrdeApplyTypeService;

    //大部位
    @Autowired
    IMetOrdeBigexampartService metOrdeBigexampartService;

    //执行部位
    @Autowired
    IMetOrdeExampartService metOrdeExampartService;

    //常数表
    @Autowired
    IDawnCodeInfoService dawnCodeInfoService;

    //术语表
    @Autowired
    IMetOrdtUndrugtermService metOrdtUndrugtermService;

    /**
     * 查询电子申请单
     * 
     * @param id 电子申请单主键
     * @return 电子申请单
     */
    @Override
    public BizElecApp selectBizElecAppById(Long id)
    {
        return bizElecAppMapper.selectBizElecAppById(id);
    }

    /**
     * 查询电子申请单列表
     * 
     * @param bizElecApp 电子申请单
     * @return 电子申请单
     */
    @Override
    public List<BizElecApp> selectBizElecAppList(BizElecApp bizElecApp)
    {
        return bizElecAppMapper.selectBizElecAppList(bizElecApp);
    }

    /**
     * 新增电子申请单
     * 
     * @param bizElecApp 电子申请单
     * @return 结果
     */
    @Override
    public int insertBizElecApp(BizElecApp bizElecApp)
    {
        bizElecApp.setCreateTime(DateUtils.getNowDate());
        int num = bizElecAppMapper.insertBizElecApp(bizElecApp);
        return num;
    }

    /**
     * 修改电子申请单
     * 
     * @param bizElecApp 电子申请单
     * @return 结果
     */
    @Override
    public int updateBizElecApp(BizElecApp bizElecApp)
    {
        int num = bizElecAppMapper.updateBizElecApp(bizElecApp);
        this.check(bizElecApp);
        return num;
    }

    /**
     * 批量删除电子申请单
     * 
     * @param ids 需要删除的电子申请单主键
     * @return 结果
     */
    @Override
    public int deleteBizElecAppByIds(String ids)
    {
        return bizElecAppMapper.deleteBizElecAppByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除电子申请单信息
     * 
     * @param id 电子申请单主键
     * @return 结果
     */
    @Override
    public int deleteBizElecAppById(Long id)
    {
        return bizElecAppMapper.deleteBizElecAppById(id);
    }

    @Override
    public void check(BizElecApp bizElecApp){
        List<BizElecApp> list = bizElecAppMapper.selectBizElecAppList(bizElecApp);
        StringBuilder strBuilder = new StringBuilder();
        for (BizElecApp obj : list) {
            strBuilder.setLength(0);
            //非空检测
            if (StringUtils.isBlank(obj.getShuyu())) {
                strBuilder.append(String.format("@【术语名称】不能为空。", obj.getShuyu()));
            }
            if (StringUtils.isBlank(obj.getWujia())) {
                strBuilder.append(String.format("@【物价名称】不能为空。", obj.getShuyu()));
            }
            if (StringUtils.isBlank(obj.getBilltype())) {
                strBuilder.append(String.format("@【申请单类型】不能为空。", obj.getShuyu()));
            }
            if (StringUtils.isBlank(obj.getMethod())) {
                strBuilder.append(String.format("@【检查方法】不能为空。", obj.getShuyu()));
            }
            if (StringUtils.isBlank(obj.getBig())) {
                strBuilder.append(String.format("@【大部位】不能为空。", obj.getShuyu()));
            }
            if (StringUtils.isBlank(obj.getSmall())) {
                strBuilder.append(String.format("@【小部位】不能为空。", obj.getShuyu()));
            }
            if(StringUtils.isNotBlank(obj.getBilltype())&&StringUtils.isNotBlank(obj.getBig())){
                MetOrdeApplyType metOrdeApplyTypeParam = new MetOrdeApplyType();
                metOrdeApplyTypeParam.setApplyTypeName(obj.getBilltype());
                List<MetOrdeApplyType> metOrdeApplyTypeList = metOrdeApplyTypeService.selectList(metOrdeApplyTypeParam);
                if (metOrdeApplyTypeList.size()==0) {
                    strBuilder.append(String.format("@申请单类型【%s】不存在，请在先在his系统中维护。", obj.getBilltype().trim()));
                }else{
                    //查询大部位
                    MetOrdeBigexampart metOrdeBigexampartParam = new MetOrdeBigexampart();
                    metOrdeBigexampartParam.setApplyTypeId(metOrdeApplyTypeList.get(0).getApplyTypeId());
                    metOrdeBigexampartParam.setBigExamPartName(obj.getBig());
                    List<MetOrdeBigexampart> metOrdeBigexampartList = metOrdeBigexampartService.selectList(metOrdeBigexampartParam);
                    if (metOrdeBigexampartList.size()==0) {
                        strBuilder.append(String.format("@大部位【%s】不存在，请在先在his系统中维护。", obj.getBig().trim()));
                    }
                }
            }
            //物价名称检测
            if(StringUtils.isNotBlank(obj.getWujia())){
                if (obj.getZtFlag() == 1) {
                    if (obj.getWujia().trim().endsWith("[复]") || obj.getWujia().trim().endsWith("复")) {
                        FinComUndruginfo finComUndruginfoParam = new FinComUndruginfo();
                        finComUndruginfoParam.setItemName(obj.getWujia().trim());
                        finComUndruginfoParam.setUnitflag("1");
                        List<FinComUndruginfo> finComUndruginfos = finComUndruginfoService.selectList(finComUndruginfoParam);
                        if (finComUndruginfos.size() > 0) {
                            if (finComUndruginfos.size() > 1) {
                                strBuilder.append(String.format("@物价项目【%s】数量大于1，需保证项目不重复。", obj.getWujia().trim()));
                            }
                        } else {
                            strBuilder.append(String.format("@物价项目【%s】不存在，请在先在his系统中维护。", obj.getWujia().trim()));
                        }
                    } else if (obj.getWujia().indexOf("+") > -1) {
                        String[] split = obj.getWujia().split("\\+");
                        List<FinComUndruginfo> finComUndruginfoList = new ArrayList<>();
                        for (int i = 0; i < split.length; i++) {
                            FinComUndruginfo finComUndruginfoParam = new FinComUndruginfo();
                            finComUndruginfoParam.setItemName(split[i].trim());
                            finComUndruginfoParam.setUnitflag("0");
                            List<FinComUndruginfo> finComUndruginfos = finComUndruginfoService.selectList(finComUndruginfoParam);
                            if (finComUndruginfos.size() > 0) {
                                if (finComUndruginfos.size() > 1) {
                                    strBuilder.append(String.format("@物价子项【%s】数量大于1，需保证项目不重复。", split[i].trim()));
                                }
                                finComUndruginfoList.add(finComUndruginfos.get(0));
                            } else {
                                strBuilder.append(String.format("@物价子项【%s】不存在，请在先在his系统中维护。", split[i].trim()));
                            }
                        }
                        //检查价格
                        if(obj.getPrice2()!=null&&finComUndruginfoList.size()>0&strBuilder.toString().length()==0){
                            BigDecimal realPrice = new BigDecimal("0.00");
                            for (int i = 0; i < finComUndruginfoList.size(); i++) {
                                realPrice = NumberUtil.add(realPrice,finComUndruginfoList.get(i).getUnitPrice());
                            }
                            Optional<BigDecimal> min = finComUndruginfoList.stream().map(FinComUndruginfo::getUnitPrice).min(BigDecimal::compareTo);
                            int num=NumberUtil.sub(obj.getPrice2(),min.get()).intValue();
                            int repeatNum=0;
                            if (!NumberUtil.equals(obj.getPrice2(), realPrice)) {
                                if (finComUndruginfoList.size() == 2) {
                                    for (int i = 1; i < num + 1; i++) {
                                        for (int j = 1; j < num + 1; j++) {
                                            BigDecimal newPirce = NumberUtil.add(NumberUtil.mul(finComUndruginfoList.get(0).getUnitPrice(), i), NumberUtil.mul(finComUndruginfoList.get(1).getUnitPrice(), j));
                                            if (NumberUtil.equals(newPirce, obj.getPrice2())) {
                                                obj.setWujiaNum(i + "," + j);
                                                repeatNum++;
                                            }
                                        }
                                    }
                                }
                                if (finComUndruginfoList.size() == 3) {
                                    for (int i = 1; i < num + 1; i++) {
                                        for (int j = 1; j < num + 1; j++) {
                                            for (int k = 1; k < num + 1; k++) {
                                                BigDecimal newPirce = NumberUtil.add(NumberUtil.mul(finComUndruginfoList.get(0).getUnitPrice(), i), NumberUtil.mul(finComUndruginfoList.get(1).getUnitPrice(), j), NumberUtil.mul(finComUndruginfoList.get(2).getUnitPrice(), k));
                                                if (NumberUtil.equals(newPirce, obj.getPrice2())) {
                                                    obj.setWujiaNum(i + "," + j + "," + k + "");
                                                    repeatNum++;
                                                }
                                            }
                                        }
                                    }
                                }
                                if(repeatNum==0){
                                    obj.setWujiaNum("");
                                    strBuilder.append(String.format("@物价项目数量无法匹配。", obj.getWujia().trim()));
                                }
                                if(repeatNum>1){
                                    obj.setWujiaNum("");
                                    strBuilder.append(String.format("@物价项目数量无法匹配，存在多种组合。", obj.getWujia().trim()));
                                }
                            }else{
                                obj.setWujiaNum("");
                            }
                        }
                    } else {
                        FinComUndruginfo finComUndruginfoParam = new FinComUndruginfo();
                        finComUndruginfoParam.setItemName(obj.getWujia().trim());
                        List<FinComUndruginfo> finComUndruginfos = finComUndruginfoService.selectList(finComUndruginfoParam);
                        if (finComUndruginfos.size() > 0) {
                            if (finComUndruginfos.size() > 1) {
                                strBuilder.append(String.format("@物价【%s】数量大于1，需保证项目不重复。", obj.getWujia()));
                            }
                            if(!NumberUtil.equals(obj.getPrice2(),finComUndruginfos.get(0).getUnitPrice())){
                                BigDecimal num = NumberUtil.div(obj.getPrice2(), finComUndruginfos.get(0).getUnitPrice());
                                if(NumberUtil.equals(obj.getPrice2(),NumberUtil.mul(finComUndruginfos.get(0).getUnitPrice(),num))){
                                    obj.setWujiaNum(String.valueOf(num.intValue()));
                                }
                            }
                        } else {
                            strBuilder.append(String.format("@物价【%s】不存在，请在先在his系统中维护。", obj.getWujia()));
                        }
                    }
                } else {
                    FinComUndruginfo finComUndruginfoParam = new FinComUndruginfo();
                    finComUndruginfoParam.setItemName(obj.getWujia().trim());
                    List<FinComUndruginfo> finComUndruginfos = finComUndruginfoService.selectList(finComUndruginfoParam);
                    if (finComUndruginfos.size() > 0) {
                        if (finComUndruginfos.size() > 1) {
                            strBuilder.append(String.format("@物价【%s】数量大于1，需保证项目不重复。", obj.getWujia()));
                        }
                        if(!NumberUtil.equals(obj.getPrice2(),finComUndruginfos.get(0).getUnitPrice())){
                            BigDecimal num = NumberUtil.div(obj.getPrice2(), finComUndruginfos.get(0).getUnitPrice());
                            if(NumberUtil.equals(obj.getPrice2(),NumberUtil.mul(finComUndruginfos.get(0).getUnitPrice(),num))){
                                obj.setZtFlag(1);
                                obj.setWujiaNum(String.valueOf(num.intValue()));
                            }
                        }
                    } else {
                        strBuilder.append(String.format("@物价【%s】不存在，请在先在his系统中维护。", obj.getWujia()));
                    }
                }
            }
            //检查方法检测
            if (StringUtils.isNotBlank(obj.getMethod())) {
                DawnCodeInfo dawnCodeInfoParam = new DawnCodeInfo();
                dawnCodeInfoParam.setConsTypeId("EXAMMETHOD");
                dawnCodeInfoParam.setConsInfoName(obj.getMethod());
                List<DawnCodeInfo> dawnCodeInfoList = dawnCodeInfoService.selectList(dawnCodeInfoParam);
                if (dawnCodeInfoList.size()==0) {
                    strBuilder.append(String.format("@检查方法【%s】未维护，请维护检查方法。", obj.getMethod()));
                }
            }
            //小部位分类检测
            if (obj.getSmallNum() < 2) {
                if(StringUtils.isNotBlank(obj.getSmall())&&StringUtils.isBlank(obj.getSmallCode())){
                    strBuilder.append(String.format("@相同小部位【%s】项目数量太少，请检查小部位是否正确。", obj.getSmallNum()));
                }
            }
            if (strBuilder.toString().length() == 0) {
                obj.setValidFlag(1);
                obj.setRemark("");
            } else {
                obj.setValidFlag(0);
                obj.setRemark(strBuilder.toString());
            }

            //编码反查赋值
            obj.setSmallCode("");//如果设置为空，会全部重新生成
            boolean isFanCha=false;
            //根据逻辑判断是否可以反查询赋值
            if(!isFanCha){
                if(isFanCha&&obj.getDepttype().startsWith("1")&&(strBuilder.toString().startsWith("@相同小部位")||StringUtils.isBlank(strBuilder.toString()))&&StringUtils.isBlank(obj.getSmallCode())){
                    isFanCha=true;
                }
            }
            if(obj.getSearchCode()==1){
                isFanCha=true;
                //obj.setSearchCode(0);
            }
            //设置只有影像科可以反查赋值
            if(isFanCha){
                //查询检查方法
                DawnCodeInfo dawnCodeInfoParam = new DawnCodeInfo();
                dawnCodeInfoParam.setConsTypeId("EXAMMETHOD");
                dawnCodeInfoParam.setConsInfoName(obj.getMethod());
                List<DawnCodeInfo> dawnCodeInfoList = dawnCodeInfoService.selectList(dawnCodeInfoParam);
                if (dawnCodeInfoList != null&&dawnCodeInfoList.size()==1) {
//                    Map<String, DawnCodeInfo> methodMap = dawnCodeInfoList.stream().collect(Collectors.toMap(DawnCodeInfo::getConsInfoName, Function.identity()));
                    obj.setMethodCode(dawnCodeInfoList.get(0).getConsInfoCode());
                }
                //查询电子执行单类型
                MetOrdeApplyType metOrdeApplyTypeParam = new MetOrdeApplyType();
                metOrdeApplyTypeParam.setApplyTypeName(obj.getBilltype());
                List<MetOrdeApplyType> metOrdeApplyTypeList = metOrdeApplyTypeService.selectList(metOrdeApplyTypeParam);
                if (metOrdeApplyTypeList != null&&metOrdeApplyTypeList.size()==1) {
                    obj.setBillTypeCode(metOrdeApplyTypeList.get(0).getApplyTypeId());

                    //查询大部位
                    MetOrdeBigexampart metOrdeBigexampartParam = new MetOrdeBigexampart();
                    metOrdeBigexampartParam.setApplyTypeId(obj.getBillTypeCode());
                    metOrdeBigexampartParam.setBigExamPartName(obj.getBig());
                    List<MetOrdeBigexampart> metOrdeBigexampartList = metOrdeBigexampartService.selectList(metOrdeBigexampartParam);
                    if (metOrdeBigexampartList.size()==0) {
                        MetOrdeBigexampart metOrdeBigexampart = new MetOrdeBigexampart();
                        metOrdeBigexampart.setApplyTypeId(obj.getBillTypeCode());
                        metOrdeBigexampart.setBigExamPartName(obj.getBig());
                        metOrdeBigexampart.setSortNo(1);
                        metOrdeBigexampart.setValidState("1");
                        metOrdeBigexampart.setOperCode("admin");
                        metOrdeBigexampart.setCreateDate(new Date());
                        metOrdeBigexampart.setOperDate(new Date());
                        int num = metOrdeBigexampartService.insert(metOrdeBigexampart);
                    }else if (metOrdeBigexampartList.size()==1) {
                        obj.setBigCode(metOrdeBigexampartList.get(0).getBigExamPartId());

                        //查询执行部位
                        MetOrdeExampart metOrdeExampartParam = new MetOrdeExampart();
                        metOrdeExampartParam.setApplyTypeId(obj.getBillTypeCode());
                        metOrdeExampartParam.setBigExamPartId(obj.getBigCode());
                        metOrdeExampartParam.setExamPartName(obj.getSmall());
                        List<MetOrdeExampart> metOrdeExampartList = metOrdeExampartService.selectList(metOrdeExampartParam);
                        if (metOrdeExampartList != null&&metOrdeExampartList.size()==1) {
                            obj.setSmallCode(metOrdeExampartList.get(0).getExamPartId());
                        }else{
                            //判断执行部位是否存在如果不存在，则添加到基础数据中
                            boolean insertBaseInfo=true;
                            if (insertBaseInfo&&metOrdeExampartList.size()==0) {
                                MetOrdeExampart metOrdeExampart = new MetOrdeExampart();
                                metOrdeExampart.setExamPartName(obj.getSmall());
                                metOrdeExampart.setSortNo(1);
                                metOrdeExampart.setApplyTypeId(obj.getBillTypeCode());
                                metOrdeExampart.setBigExamPartId(obj.getBigCode());
                                metOrdeExampart.setValidState("1");
                                metOrdeExampart.setCreateDate(new Date());
                                metOrdeExampart.setOperCode("admin");
                                metOrdeExampart.setOperDate(new Date());
                                metOrdeExampart.setSpellCode(PinyinUtil.getFirstLetter(obj.getSmall(),"").toUpperCase());
                                metOrdeExampart.setWbCode("");
                                int num = metOrdeExampartService.insert(metOrdeExampart);
                                if(num>0) {
                                    obj.setSmallCode(metOrdeExampart.getExamPartId());
                                }
                            }
                        }
                    }
                }
                //反查物价项目
                obj.setWujiaCode("");
                if (obj.getZtFlag() == 1) {
                    if (obj.getWujia().trim().endsWith("[复]") || obj.getWujia().trim().endsWith("复")) {
                        FinComUndruginfo finComUndruginfoParam = new FinComUndruginfo();
                        finComUndruginfoParam.setItemName(obj.getWujia().trim());
                        finComUndruginfoParam.setUnitflag("1");
                        List<FinComUndruginfo> finComUndruginfos = finComUndruginfoService.selectList(finComUndruginfoParam);
                        if (finComUndruginfos.size() > 0) {
                            obj.setWujiaCode(obj.getWujiaCode() + finComUndruginfos.get(0).getItemCode() + ",");
                        }
                    } else if (obj.getWujia().indexOf("+") > -1) {
                        String[] split = obj.getWujia().trim().split("\\+");
                        for (int i = 0; i < split.length; i++) {
                            FinComUndruginfo finComUndruginfoParam = new FinComUndruginfo();
                            finComUndruginfoParam.setItemName(split[i].trim());
                            finComUndruginfoParam.setUnitflag("0");
                            List<FinComUndruginfo> finComUndruginfos = finComUndruginfoService.selectList(finComUndruginfoParam);
                            if (finComUndruginfos.size() > 0) {
                                obj.setWujiaCode(obj.getWujiaCode() + finComUndruginfos.get(0).getItemCode() + ",");
                            }
                        }
                    }else{
                        FinComUndruginfo finComUndruginfoParam = new FinComUndruginfo();
                        finComUndruginfoParam.setItemName(obj.getWujia().trim());
                        finComUndruginfoParam.setUnitflag("0");
                        List<FinComUndruginfo> finComUndruginfos = finComUndruginfoService.selectList(finComUndruginfoParam);
                        if (finComUndruginfos.size() > 0) {
                            obj.setWujiaCode(obj.getWujiaCode() + finComUndruginfos.get(0).getItemCode() + ",");
                        }
                    }
                } else {
                    FinComUndruginfo finComUndruginfoParam = new FinComUndruginfo();
                    finComUndruginfoParam.setItemName(obj.getWujia().trim());
                    List<FinComUndruginfo> finComUndruginfos = finComUndruginfoService.selectList(finComUndruginfoParam);
                    if (finComUndruginfos.size() > 0) {
                        obj.setWujiaCode(obj.getWujiaCode() + finComUndruginfos.get(0).getItemCode() + ",");
                    }
                }
            }
            obj.setZdyCode(String.valueOf(2000L+obj.getId()));
            bizElecAppMapper.updateBizElecApp(obj);
        }
    }

    private BizElecApp addWuJiaNum(BizElecApp bizElecApp){


        return bizElecApp;
    }

    @Override
    public AjaxResult changeOnLineStatus(BizElecApp bizElecApp)
    {
        BizElecApp bizElecAppTemp = selectBizElecAppById(bizElecApp.getId());
        if(bizElecAppTemp.getOnLine()!=bizElecApp.getOnLine()){
            bizElecAppTemp.setOnLine(bizElecApp.getOnLine());
        }
        //导入术语和物价
        if(StringUtils.isBlank(bizElecAppTemp.getBillTypeCode())){
            return AjaxResult.warn("电子申请单类型编码为空！");
        }
        if(StringUtils.isBlank(bizElecAppTemp.getMethodCode())){
            return AjaxResult.warn("检查方法编码为空！");
        }
        if(StringUtils.isBlank(bizElecAppTemp.getBigCode())){
            return AjaxResult.warn("大部位编码为空！");
        }
        if(StringUtils.isBlank(bizElecAppTemp.getSmallCode())){
            return AjaxResult.warn("执行部位编码为空！");
        }
        //获取序列
        if(StringUtils.isBlank(bizElecAppTemp.getShuyuCode())){
            bizElecAppTemp.setShuyuCode("F" + org.apache.commons.lang3.StringUtils.leftPad(finComUndruginfoService.selectSeq(), 11, "0"));
        }
        AjaxResult ajaxResult = importShuyuWuJia(bizElecAppTemp);
        if(ajaxResult.isSuccess()){
            //更新状态
            bizElecAppTemp.setOnLine(1);
            int num = updateBizElecApp(bizElecAppTemp);
            if(num>0){
                return AjaxResult.success("状态变更成功！");
            }
        }
        return AjaxResult.error("状态变更失败！");
    }


    @Override
    @Transactional
    public AjaxResult importShuyuWuJia(BizElecApp bizElecApp) {
        //插入物价表
        //去除尾部逗号
        if (bizElecApp.getWujiaCode().trim().endsWith(",")) {
            bizElecApp.setWujiaCode(bizElecApp.getWujiaCode().substring(0, bizElecApp.getWujiaCode().length() - 1));
        }
        //录入的是复合项目，赋值原来的物价项目
        if (bizElecApp.getWujia().trim().endsWith("[复]")) {
            //组套表添加明细数据
            FinComUndrugztinfo finComUndrugztinfoParam = new FinComUndrugztinfo();
            finComUndrugztinfoParam.setPackageCode(bizElecApp.getWujiaCode());
            List<FinComUndrugztinfo> finComUndrugztinfoList = finComUndrugztinfoService.selectList(finComUndrugztinfoParam);
            finComUndrugztinfoList.stream().forEach(obj -> {
                obj.setPackageCode(bizElecApp.getShuyuCode());
                obj.setPackageName(bizElecApp.getShuyu());
                obj.setOperCode("100001");
                obj.setOperDate(new Date());
                finComUndrugztinfoService.insert(obj);
            });

            //物价表添加组套
            FinComUndruginfo finComUndruginfoNew = finComUndruginfoService.selectByPrimaryKey(bizElecApp.getWujiaCode());
            finComUndruginfoNew.setSysClass("UC");//系统类别
            finComUndruginfoNew.setItemCode(bizElecApp.getShuyuCode());
            finComUndruginfoNew.setItemName(bizElecApp.getShuyu());
            finComUndruginfoNew.setFeeCode(bizElecApp.getMinFeeCode());//最小费用
            finComUndruginfoNew.setUnitflag("1");//组套和明细标志
            finComUndruginfoNew.setValidState("1");//有效性
            finComUndruginfoNew.setConfirmFlag("1");//确认标志  0 不需要确认 1 需要确认
            finComUndruginfoNew.setExedeptCode("");//执行科室3001|3006|3064|3056|7211
            finComUndruginfoNew.setGbCode(bizElecApp.getZdyCode());//国家编码
            finComUndruginfoNew.setInternationalCode(bizElecApp.getZdyCode());//国际标准代码
            finComUndruginfoNew.setInputCode(bizElecApp.getZdyCode());//输入码
            finComUndruginfoNew.setSpellCode(StringUtils.substring(PinyinUtil.getFirstLetter(bizElecApp.getShuyu(),"").toUpperCase(),0,7));//拼音
            finComUndruginfoNew.setConsentFlag("0");//是否需要打印知情同意书（0需要，1不需要）
            finComUndruginfoNew.setNeedbespeak("0");//是否需要预约 1 需要 0 不需要
            finComUndruginfoNew.setOperCode("100001");
            finComUndruginfoNew.setOperDate(new Date());
            finComUndruginfoService.insert(finComUndruginfoNew);
        } else {
            //录入的是明细项目使用加号连接，需要自己创建复合物价项目
            String[] itemCodes = bizElecApp.getWujiaCode().trim().split(",");
            String[] wuJiaNum = bizElecApp.getWujiaNum().trim().split(",");
            if(itemCodes.length!=wuJiaNum.length){
                return AjaxResult.error("子项目对应的数量不匹配");
            }
            //组套表添加明细数据
            FinComUndruginfo finComUndruginfoTemp1=null;
            for (int i = 0; i < itemCodes.length; i++) {
                finComUndruginfoTemp1 = finComUndruginfoService.selectByPrimaryKey(itemCodes[i]);
                FinComUndrugztinfo finComUndrugztinfo = new FinComUndrugztinfo();
                finComUndrugztinfo.setPackageCode(bizElecApp.getShuyuCode());
                finComUndrugztinfo.setPackageName(bizElecApp.getShuyu());
                finComUndrugztinfo.setItemCode(finComUndruginfoTemp1.getItemCode());
                finComUndrugztinfo.setItemName(finComUndruginfoTemp1.getItemName());
                finComUndrugztinfo.setQty(new BigDecimal(wuJiaNum[i]));
                finComUndrugztinfo.setSpellCode(finComUndruginfoTemp1.getSpellCode());//拼音
                finComUndrugztinfo.setSortId(new BigDecimal("1"));
                finComUndrugztinfo.setValidState("1");
                finComUndrugztinfo.setOperCode("100001");
                finComUndrugztinfo.setOperDate(new Date());
                finComUndrugztinfoService.insert(finComUndrugztinfo);
            }
            //物价表添加组套
            FinComUndruginfo finComUndruginfoNew = finComUndruginfoService.selectByPrimaryKey(itemCodes[0]);
            finComUndruginfoNew.setSysClass("UC");//系统类别
            finComUndruginfoNew.setItemCode(bizElecApp.getShuyuCode());
            finComUndruginfoNew.setItemName(bizElecApp.getShuyu());
            finComUndruginfoNew.setFeeCode(bizElecApp.getMinFeeCode());//最小费用
            finComUndruginfoNew.setUnitflag("1");//组套和明细标志
            finComUndruginfoNew.setValidState("1");//有效性
            finComUndruginfoNew.setConfirmFlag("1");//确认标志  0 不需要确认 1 需要确认
            finComUndruginfoNew.setExedeptCode("");//执行科室3001|3006|3064|3056|7211
            finComUndruginfoNew.setGbCode(bizElecApp.getZdyCode());//国家编码
            finComUndruginfoNew.setInternationalCode(bizElecApp.getZdyCode());//国际标准代码
            finComUndruginfoNew.setInputCode(bizElecApp.getZdyCode());//输入码
            finComUndruginfoNew.setSpellCode(StringUtils.substring(PinyinUtil.getFirstLetter(bizElecApp.getShuyu(),"").toUpperCase(),0,7));//拼音
            finComUndruginfoNew.setConsentFlag("0");//是否需要打印知情同意书（0需要，1不需要）
            finComUndruginfoNew.setNeedbespeak("0");//是否需要预约 1 需要 0 不需要
            finComUndruginfoNew.setOperCode("100001");
            finComUndruginfoNew.setOperDate(new Date());
            finComUndruginfoService.insert(finComUndruginfoNew);
        }

        //插入术语表
        MetOrdtUndrugterm metOrdtUndrugterm = new MetOrdtUndrugterm();
        metOrdtUndrugterm.setTermClassId("1");//分类
        metOrdtUndrugterm.setTermClassName("1");
        metOrdtUndrugterm.setTermId(bizElecApp.getShuyuCode());
        metOrdtUndrugterm.setTermName(bizElecApp.getShuyu());
        metOrdtUndrugterm.setSpecs("");//规格
        metOrdtUndrugterm.setVisitType("0");//应用范围e(0全院，1门诊，2住院)
        metOrdtUndrugterm.setValidFlag("1");
        metOrdtUndrugterm.setSortNo(1);
        metOrdtUndrugterm.setPriceRef(new BigDecimal("0.00"));//参考价格
        metOrdtUndrugterm.setChargeFlag("1");//是否需要收费
        metOrdtUndrugterm.setPricingFlag("0");//用于标记该术语中的物价是否需要到相应科室划价
        metOrdtUndrugterm.setConsentFlag("0");//医生开医嘱时，系统通过此字段判断是否提示医生要求患者填写知情同意书
        metOrdtUndrugterm.setDruginFlag("0");//造影剂
        metOrdtUndrugterm.setConfirmFlag("");//是否需要终端确认（0不需要确认，1需要确认）
        metOrdtUndrugterm.setSexLimit("");//性别限制
        metOrdtUndrugterm.setMemo("");//备注
        metOrdtUndrugterm.setDocmoTip("");//医生开立医嘱用到此术语时，系统提示给医生的信息
        metOrdtUndrugterm.setExecDepts("");//可用执行科室范围，供医生开立医嘱和护士接收医嘱管理执行档时选择执行科室
        metOrdtUndrugterm.setDefdeptType("");//默认执行科室类型e(0登录科室、1患者所在科室)
        metOrdtUndrugterm.setSheetType(bizElecApp.getBillTypeCode());//申请单类型
        metOrdtUndrugterm.setCriticalState("");//病情标识e(0正常、1病重、2病危)
        metOrdtUndrugterm.setNurseGrade("");//护理级别标识e(LV1一级护理、LV2二级护理、LV3三级护理、LVS特级护理)
        metOrdtUndrugterm.setLabTime(null);//检验测定时间
        metOrdtUndrugterm.setFincheckFlag("1");//物价是否审批
        metOrdtUndrugterm.setSpellCode("");//拼音码
        metOrdtUndrugterm.setWbCode("");//五笔码
        metOrdtUndrugterm.setCustomCode("");//自定义码
        metOrdtUndrugterm.setMappingCode("");//对照码
        metOrdtUndrugterm.setShortName("");//简称
        metOrdtUndrugterm.setNickName("");//别名
        metOrdtUndrugterm.setSiGrade("");//医保类别
        metOrdtUndrugterm.setEnglishName("");//英文名
        metOrdtUndrugterm.setUnit("");//单位
        metOrdtUndrugterm.setOperCode("100001");
        metOrdtUndrugterm.setCreateDate(new Date());
        metOrdtUndrugterm.setOperDate(new Date());
        metOrdtUndrugterm.setExtData1("elecapp");
        MetOrdtUndrugterm metOrdtUndrugterm1 = metOrdtUndrugtermService.selectByPrimaryKey(metOrdtUndrugterm.getTermId());
        if(metOrdtUndrugterm1!=null){
            metOrdtUndrugtermService.updateByPrimaryKeySelective(metOrdtUndrugterm);
        }else{
            metOrdtUndrugtermService.insert(metOrdtUndrugterm);
        }
        return AjaxResult.success();
    }

}

package com.neuhis.his.service.impl.winlis;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.neuhis.his.domain.entity.winlis.LasRtResult;
import com.neuhis.his.domain.vo.bjca.BjCaResult;
import com.neuhis.his.domain.vo.bjca.CaResultVo;
import com.neuhis.his.domain.vo.bjca.CaStartVo;
import com.neuhis.his.domain.vo.winlis.LasSapCadataWatingSignVo;
import com.neuhis.his.domain.vo.winlis.LasSapSampleregVo;
import com.neuhis.his.service.IBjCaService;
import com.neuhis.his.service.winlis.ILasSapSampleregService;
import com.neuhis.his.service.winlis.IWinLisService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StopWatch;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Winlis相关
 *
 * @author dazer
 * @date 2025/3/4 17:38
 **/
@Slf4j
@Service
@DataSource(value = DataSourceType.WINLIS)
public class WinLisServiceImpl implements IWinLisService {
    /**
     * 线程池
     * Executors.newFixedThreadPool(10);
     * 这里不限制大小，线程会按照最大能力，开启，限制了大小，比如：10， 就一共只开启这么多线程
     * 核心线程：60个；当线程超过核心线程会增加到最大线程：120个；当超过队列：500个，就会抛弃掉；
     * 队列数量不能太多：否则oom
     */
    private static ThreadPoolExecutor executorService = new ThreadPoolExecutor(20, 50, 60L, TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(5000), new ThreadFactoryBuilder().setNameFormat("winlisca-task-thread-pool-%d").build());
    @Autowired
    private ILasSapSampleregService lasSapSampleregService;
    @Autowired
    private IBjCaService bjCaService;
    /**
     * startAutoSign启动自动签名获取的签名数据，[签名任务id]
     * 使用过的任务id: SD_4c6ec5f6-22e3-4fae-b2aa-681e5beacf1e
     * 使用过的任务id: SD_892d8817-4a96-445c-a5c1-2eb9f334fecc
     */
    private String autoSignSignDataId = "SD_4c6ec5f6-22e3-4fae-b2aa-681e5beacf1e";


    @Override
    public String getWinLisCaOriginText(String testdate, String machineid, String sampleId) {
        LasSapSampleregVo reg = lasSapSampleregService.selectLasSapSampleregVo(testdate, machineid, sampleId);
        if (reg == null) {
            return "";
        }
        List<String> items = new ArrayList<>();
        for (int i = 0; reg.getRtResultList() != null && i < reg.getRtResultList().size(); i++) {
            LasRtResult rt = reg.getRtResultList().get(i);
            String srcItem =
                    "ITEMID:"+strDef(rt.getItemid() )+
                    ",ITEMNAME:"+strDef(rt.getItemname() )+
                    ",REPORTVALUE:"+strDef(rt.getReportvalue() )+
                    ",ORGVALUE:"+strDef(rt.getOrgvalue() )+
                    ",DESCVALUE:"+strDef(rt.getDescvalue() )+
                    ",CUTOFF:"+strDef(rt.getCutoff() )+
                    ",ODVALUE:"+strDef(rt.getOdvalue() )+
                    ",SCO:"+strDef(rt.getSco() )+
                    ",MEMOVALUE:"+strDef(rt.getMemovalue() )+
                    ",ALERTEXPLAIN:" + //ALERTEXPLAIN 不存在
                    ",ALERTFLAG:"+strDef(rt.getAlertflag() )+
                    ",AUTOCONFIRMINFO:"+strDef(rt.getAutoconfirminfo() )+
                    ",AUTOCONFIRMSIGN:"+strDef(rt.getAutoconfirmsign() )+
                    ",BARCODE:"+strDef(rt.getBarcode() )+
                    ",Calfomula:" +//Calfomula 无字段
                    ",CHECKSTATE:"+strDef(rt.getCheckstate() )+
                    ",COMMTIME:"+DateUtil.format(rt.getCommtime(), DatePattern.NORM_DATETIME_FORMAT)+//2025-02-28 14:42:49
                    ",CONFIRMTIME:" +//CONFIRMTIME 不存在
                    ",DOTNUM:-1" +//DOTNUM 不存在
                    ",ENGNAME:"+strDef(rt.getEngname() )+
                    ",EXECSQN:"+strDef(reg.getExecsqn() )+//las_sap_samplereg#EXECSQN
                    ",TESTDATE:"+strDef(rt.getTestdate() )+
                    ",MACHINEID:"+strDef(rt.getMachineid() )+
                    ",HISITEMID:"+strDef(rt.getHisitemid() )+
                    ",LOINCID:"+strDef(rt.getLoincid() )+
                    ",SAMPLEID:"+strDef(rt.getSampleid() )+
                    ",PRINTSEQ:"+strDef(rt.getPrintseq() )+
                    ",TESTTIME:"+strDef(rt.getItemname() )+//2025-02-28 14:42:49
                    ",RERUNVALUE:"+strDef(rt.getRerunvalue() )+
                    ",RESULTLIST:"+strDef(rt.getResultlist() )+
                    ",VALUESRC:"+strDef(rt.getValuesrc() )+
                    ",RERUNFLAG:"+strDef(rt.getRerunflag() )+
                    ",RANGEINFO:"+strDef(rt.getRangeinfo() )+
                    ",UNIT:"+strDef(rt.getUnit() )+
                    ",RESULTFLAG:"+strDef(rt.getResultflag() )+
                    ",PATIENTID:"+strDef(rt.getPatientid() )+
                    ",PATIENTTYPE:"+strDef(rt.getPatienttype() )+
                    ",SAMPLETYPE:"+strDef(rt.getSampletype() )+
                    ",TESTMACHINEID:"+strDef(rt.getTestmachineid() )+
                    ",RACKCUP:"+strDef(rt.getRackcup() )+
                    ",PRINTROW:"+strDef(rt.getPrintrow() )+
                    ",RANGELIMIT:"+strDef(rt.getRangelimit() )+
                    ",METHOD:"+strDef(rt.getMethod())
                    ;
            items.add(srcItem);
        }
        String srcRegData = "#REG:TESTDATE:"+ strDef(reg.getTestdate() )+ //reg.testdate 20250227
                "|MACHINEID:"+ strDef(reg.getMachineid() )+//reg.machineid, WSW_caris200
                "|SAMPLEID:"+ strDef(reg.getMachineid() )+//reg.sampleid 9999
                "|BARCODE:"+ strDef(reg.getBarcode() )+//reg.barcode 1010449586
                "|PATIENTTYPE:" + strDef(reg.getPatienttype() )+//reg.patienttype 其他
                "|PATIENTID:"+ strDef(reg.getPatientid() )+//reg.PATIENTID
                "|PATIENTNAME:"+ strDef(reg.getPatientname() )+//reg.PATIENTNAME 田斌
                "|PATIENTSEX"+ strDef(reg.getPatientsex())+":PATIENTAGE"+ strDef(reg.getPatientage())+":PATIENTAGEUNIT:"+ strDef(reg.getPatientageunit())+ //PATIENTSEX:女PATIENTAGE:52PATIENTAGEUNIT:岁,
                "|DEPTNAME:"+ strDef(reg.getDeptname() )+
                "|WARDNAME:"+ strDef(reg.getWardname() )+
                "|HISITEMIDLIST:"+ strDef(reg.getHisitemidlist())+ //F00000019999
                "|HISITEMNAMELIST:"+ strDef(reg.getHisitemnamelist())+ //[组套]白细胞介素6
                "|EXECSQN:"+  strDef(reg.getExecsqn() )+ //F00000019999+1010449586
                "|ACCEPTERID:"+ strDef(reg.getAccepterid() )+//003259
                "|ACCEPTERNAME:"+ strDef(reg.getAcceptername() )+//郭宇
                "|ACCEPTTIME:"+ DateUtil.format(reg.getAccepttime(), DatePattern.NORM_DATETIME_FORMAT)+//2025-02-28 14:41:13
                "|APPROVERID:" + strDef(reg.getApproverid())+//003142
                "|APPROVERNAME:"+ strDef(reg.getApprovername())+//雷杨犇
                "|APPROVETIME:"+DateUtil.format(reg.getApprovetime(), DatePattern.NORM_DATETIME_FORMAT)+//2025-02-28 17:29:40
                "|BARCODEMEMO:"+ strDef(reg.getBarcodememo() )+
                "|BARPRTINTTIME:"+DateUtil.format(reg.getBarprinttime(), DatePattern.NORM_DATETIME_FORMAT)+ //字段单次写错了 0001-01-01 00:00:00
                "|BIRTHDAY:"+DateUtil.format(reg.getBirthday(), DatePattern.NORM_DATE_FORMAT)+//0001-01-01
                "|CHECKTIME:"+DateUtil.format(reg.getChecktime(), DatePattern.NORM_DATE_FORMAT)+ //2025-02-28 14:41:13
                "|COMMTIME:" + //COMMTIME 没有字段 0001-01-01 00:00:00
                "|CONFIRMSTATE:" +strDef(reg.getConfirmstate())+ //1
                "|ALERTSTATE:"+ strDef(reg.getAlertstate() )+//0
                "|CONFIRMTIMELIMIT:"+ //CONFIRMTIMELIMIT 没有字段  0
                "|DEPTID:"+ strDef(reg.getDeptid() )+
                "|DIAGNOSIS:"+ strDef(reg.getDiagnosis() )+
                "|DIAGNOSISID:"+ strDef(reg.getDiagnosisid() )+
                "|DOCTORID:"+ strDef(reg.getDoctorid() )+
                "|DOCTORNAME:" + strDef(reg.getDoctorname())+
                "|DOCTORTEL:"+ //DOCTORTEL 没有字段
                "|DOCUMENTID:"+ strDef(reg.getDocumentid() )+
                "|DOCUMENTTIME:"+DateUtil.format(reg.getDocumenttime(), DatePattern.NORM_DATETIME_FORMAT)  +//0001-01-01 00:00:00
                "|DOCUMNETNAME:"+ strDef(reg.getDocumentname() )+//字段单次写错了，documentname
                "|EMC:0" +
                "|EXECDEPTID:"+ strDef(reg.getExecdeptid() )+//1044
                "|EXECDEPTNAME:"+ strDef(reg.getExecdeptname() )+//医学检验科
                "|EXECSQN2:"+ strDef(reg.getExecsqn2() )+
                "|GROUPID:"+ strDef(reg.getGroupid() )+//02
                "|GROUPNAME:" +//GROUPNAME 没有字段
                "|GROUPTEL:" +//GROUPTEL 没有字段
                "|HISITEMPRICE:"+ strDef(reg.getHisitemprice() )+//43
                "|HOSPITALID:" + strDef(reg.getHospitalid())+
                "|LSPTESTFORM:" + strDef(reg.getLsptestform())+
                "|INCEPTORID:"+ strDef(reg.getInceptorid() )+
                "|INCEPTORNAME:"+DateUtil.format(reg.getIncepttime(), DatePattern.NORM_DATETIME_FORMAT)+
                "|INCEPTTIME:"+DateUtil.format(reg.getIncepttime(), DatePattern.NORM_DATETIME_FORMAT)  +//2025-02-28 14:41:13
                "|MACHINENAME:" +//MACHINENAME 没有字段
                "|MEMO:" +strDef(reg.getMemo())+
                "|MENSTRUALCYCLE:" +strDef(reg.getMenstrualcycle())+
                "|MIXCODE:"+strDef(reg.getMixcode() )+
                "|NURSEID:"+strDef(reg.getNurseid() )+
                "|NURSENAME:"+strDef(reg.getNursename() )+
                "|ORDERTIME:"+DateUtil.format(reg.getOrdertime(), DatePattern.NORM_DATETIME_FORMAT)+//2025-02-28 14:41:13
                "|PASSPORTNO:" +strDef(reg.getPassportno())+
                "|PATIENTBEDNO:" +strDef(reg.getPatientbedno())+
                "|PATIENTID2:" +strDef(reg.getPatientid2())+
                "|PATIENTID3:"+strDef(reg.getPatientid3() )+
                "|PATIENTIDENNO:"+strDef(reg.getPatientidenno() )+
                "|PATIENTSEQ:" +strDef(reg.getPatientseq())+
                "|PATIENTSITE:" +strDef(reg.getPatientsite())+
                "|PATIENTRACE:"+strDef(reg.getPatientrace() )+
                "|PATIENTTEL:"+strDef(reg.getPatienttel() )+
                "|PRINTEDTIME:"+DateUtil.format(reg.getPrintedtime(), DatePattern.NORM_DATETIME_FORMAT)+//0001-01-01 00:00:00
                "|PRINTERID:"+strDef(reg.getPatientid() )+
                "|PRINTERNAME:"+strDef(reg.getPrintername() )+
                "|REPORTTIME:"+DateUtil.format(reg.getReporttime(), DatePattern.NORM_DATETIME_FORMAT)  +//0001-01-01 00:00:00
                "|RESULTTIME:"+DateUtil.format(reg.getResulttime(), DatePattern.NORM_DATETIME_FORMAT)  +//0001-01-01 00:00:00
                "|SAMPLEGETID:"+strDef(reg.getSamplegetid())  +
                "|SAMPLEGETNAME:"+strDef(reg.getSamplegetname())  +
                "|SAMPLEPOSITION:"+strDef(reg.getSampleposition())  +
                "|SAMPLESTATE:"+strDef(reg.getSamplestate())  +
                "|SENDERID:"+strDef(reg.getSenderid())  +
                "|SENDERNAME:"+strDef(reg.getSendername())  +
                "|SENDFORMID:"+strDef(reg.getSenderid())  +
                "|SAMPLETIME:"+DateUtil.format(reg.getSampletime(), DatePattern.NORM_DATETIME_FORMAT)+//0001-01-01 00:00:00
                "|SENDTIME:"+DateUtil.format(reg.getSendtime(), DatePattern.NORM_DATETIME_FORMAT)+//0001-01-01 00:00:00
                "|TESTTYPE:" +strDef(reg.getTesttype() )+
                "|TESTTYPEEXTEND:" +
                "|WARDID:" +strDef(reg.getWardid() )+
                "|TRANSLATIONINFO:" +strDef(reg.getTranslationinfo() )+
                "|URINEQTY:" +strDef(reg.getUrineqty() )+
                "|WARDPHONE:"+//WARDPHONE 没有字段
                "|ISGCP:" +strDef(reg.getIsgcp() )+
                "|ISHIGHRISK:"+strDef(reg.getIshighrisk())  +
                "|IsLSPReApproved:" +//IsLSPReApproved 没有字段
                "|ISREJECT:" +//ISREJECT 没有字段
                "|PRINTSTATE:" +strDef(reg.getPrintstate() )+
                "|ACTUALITEMCOUNT:"+strDef(reg.getActualitemcount())  +
                "|AUTOCONFIRMINFO:"+strDef(reg.getAutoconfirminfo() )+
                "|BARCODE2:" +strDef(reg.getBarcode2() )+
                "|DESCVALUE:"+ //DESCVALUE 没有字段
                "|EXTRAINFO:" +strDef(reg.getExtrainfo() )+ //有该字段 怀孕次数|^^^孕周|^^^孕周天|^^^体重|^^^多胞胎|^^^吸烟|^^^胰岛素依赖|^^^人种|^^^
                "|PICTUREPATH:"+
                "|PLANITEMCOUNT:"+strDef(reg.getPlanitemcount())  +//1
                "|RACKCUP:" +strDef(reg.getRackcup() )+
                "|STATE:"+strDef(reg.getState() )+ //0000000000000000
                "|STATE2:"+strDef(reg.getState2())  +//00000000000100000000000000000000
                "|TESTEDITEMCOUNT:" +strDef(reg.getTesteditemcount() )+//1
                "|SAMPLETYPE:" +strDef(reg.getSampletype() )+//血清
                "|LISMEMO::" +strDef(reg.getLismemo() )+//测试DESCVALUE
                "|DESC1:" +//DESC1
                "|DESC2:" +//DESC2 没有字段
                "|MorphologyDesc1:" +//MorphologyDesc1 没有字段
                "|MorphologyDesc2:" +//MorphologyDesc2 没有字段
                "|MorphologyDesc3:" +//MorphologyDesc3 没有字段
                "|MorphologyDesc4:" +//MorphologyDesc4 没有字段
                //"|#RESULT:ITEMID:IL-6,ITEMNAME:白介素6,REPORTVALUE:5,ORGVALUE:,DESCVALUE:,CUTOFF:,ODVALUE:,SCO:,MEMOVALUE:,ALERTEXPLAIN:,ALERTFLAG:5,AUTOCONFIRMINFO:,AUTOCONFIRMSIGN:,BARCODE:1010449586,Calfomula:,CHECKSTATE:,COMMTIME:2025-02-28 14:42:49,CONFIRMTIME:,DOTNUM:-1,ENGNAME:bjs6,EXECSQN:,TESTDATE:20250228,MACHINEID:WSW_caris200,HISITEMID:F00000019999,LOINCID:IL-6,SAMPLEID:9999,PRINTSEQ:10000,TESTTIME:2025-02-28 14:42:49,RERUNVALUE:,RESULTLIST:5,VALUESRC:,RERUNFLAG:,RANGEINFO:0--7,UNIT:pg/ml,RESULTFLAG:Normal,PATIENTID:,PATIENTTYPE:其他,SAMPLETYPE:血清,TESTMACHINEID:,RACKCUP:,PRINTROW:1,RANGELIMIT:,METHOD:" +
                "|#RESULT:" + StrUtil.join("|", items)+
                "|#APPROVER:PERSONID:"+strDef(reg.getApproverid())  +//approverid
                "|PERSONNAME:"+strDef(reg.getApprovername())  +//approvername
                "|CACARDID:"+strDef(reg.getCacardid()); //身份证号码， select t.cacardid from las_rol_person t where t.personid = '003142'
            log.info("开始生成代签名原文\n：" +
                    "testdate=" + testdate + "\n"+
                    "machineid" + machineid + "\n"+
                    "sampleId=" + sampleId + "\n"+
                    "生成原文：" + srcRegData);

        //#REG:TESTDATE:20250228|MACHINEID:WSW_caris200|SAMPLEID:WSW_caris200|BARCODE:1010449586|PATIENTTYPE:其他|PATIENTID:null|PATIENTNAME:田斌|PATIENTSEXnull:PATIENTAGEnull:PATIENTAGEUNIT:null|DEPTNAME:null|WARDNAME:null|HISITEMIDLIST:F00000019999|HISITEMNAMELIST:[组套]白细胞介素6|EXECSQN:F00000019999+1010449586|ACCEPTERID:003259|ACCEPTERNAME:郭宇|ACCEPTTIME:2025-02-28 14:41:13|APPROVERID:null|APPROVERNAME:null|APPROVETIME:null|BARCODEMEMO:null|BARPRTINTTIME:2025-02-28 14:41:13|BIRTHDAY:0001-01-01|CHECKTIME:2025-02-28|COMMTIME:|CONFIRMSTATE:2|ALERTSTATE:null|CONFIRMTIMELIMIT:|DEPTID:null|DIAGNOSIS:null|DIAGNOSISID:null|DOCTORID:null|DOCTORNAME:null|DOCTORTEL:|DOCUMENTID:null|DOCUMENTTIME:null|DOCUMNETNAME:null|EMC:0|EXECDEPTID:1044|EXECDEPTNAME:医学检验科|EXECSQN2:null|GROUPID:02|GROUPNAME:|GROUPTEL:|HISITEMPRICE:43|HOSPITALID:null|LSPTESTFORM:00000000000000000000000000000000|INCEPTORID:null|INCEPTORNAME:Fri Feb 28 14:41:13 CST 2025|INCEPTTIME:2025-02-28 14:41:13|MACHINENAME:|MEMO:null|MENSTRUALCYCLE:null|MIXCODE:null|NURSEID:null|NURSENAME:null|ORDERTIME:2025-02-28 14:41:13|PASSPORTNO:null|PATIENTBEDNO:null|PATIENTID2:null|PATIENTID3:null|PATIENTIDENNO:null|PATIENTSEQ:null|PATIENTSITE:null|PATIENTRACE:null|PATIENTTEL:null|PRINTEDTIME:null|PRINTERID:null|PRINTERNAME:null|REPORTTIME:0001-01-01 00:00:00|RESULTTIME:null|SAMPLEGETID:null|SAMPLEGETNAME:null|SAMPLEPOSITION:null|SAMPLESTATE:null|SENDERID:null|SENDERNAME:null|SENDFORMID:null|SAMPLETIME:0001-01-01 00:00:00|SENDTIME:0001-01-01 00:00:00|TESTTYPE:null|TESTTYPEEXTEND:|WARDID:null|TRANSLATIONINFO:null|URINEQTY:null|WARDPHONE:|ISGCP:0|ISHIGHRISK:0|IsLSPReApproved:|ISREJECT:|PRINTSTATE:0|ACTUALITEMCOUNT:1|AUTOCONFIRMINFO:null|BARCODE2:null|DESCVALUE:|EXTRAINFO:怀孕次数|^^^孕周|^^^孕周天|^^^体重|^^^多胞胎|^^^吸烟|^^^胰岛素依赖|^^^人种|^^^|PICTUREPATH:|PLANITEMCOUNT:1|RACKCUP:null|STATE:0000000000000000|STATE2:00000000000100000000000000000000|TESTEDITEMCOUNT:1|SAMPLETYPE:血清|LISMEMO::测试|DESC1:|DESC2:|MorphologyDesc1:|MorphologyDesc2:|MorphologyDesc3:|MorphologyDesc4:
        // |#RESULT:ITEMID:IL-6,ITEMNAME:白介素6,REPORTVALUE:5,ORGVALUE:null,DESCVALUE:null,CUTOFF:null,ODVALUE:null,SCO:null,MEMOVALUE:null,ALERTEXPLAIN:,ALERTFLAG:null,AUTOCONFIRMINFO:null,AUTOCONFIRMSIGN:null,BARCODE:1010449586,Calfomula:,CHECKSTATE:null,COMMTIME:Fri Feb 28 14:42:49 CST 2025,CONFIRMTIME:,DOTNUM:-1,ENGNAME:bjs6,EXECSQN:F00000019999+1010449586,TESTDATE:20250228,MACHINEID:WSW_caris200,HISITEMID:F00000019999,LOINCID:IL-6,SAMPLEID:9999,PRINTSEQ:10000,TESTTIME:白介素6,RERUNVALUE:null,RESULTLIST:5,VALUESRC:null,RERUNFLAG:null,RANGEINFO:0--7,UNIT:pg/ml,RESULTFLAG:null,PATIENTID:null,PATIENTTYPE:其他,SAMPLETYPE:血清,TESTMACHINEID:null,RACKCUP:null,PRINTROW:1,RANGELIMIT:null,METHOD:null
        // |#APPROVER:PERSONID:null|PERSONNAME:null|CACARDID:null
        return srcRegData;
    }

    @Override
    public CaResultVo generateBjCaInfo(String testdate, String machineid, String sampleId, String autoSignSignDataId) {
        //region 1、获取等待签名的原文
        String originText = getWinLisCaOriginText(testdate, machineid, sampleId);
        if (StrUtil.isEmpty(originText)) {
            return null;
        }
        //endregion

        //region 2、北京CA自动签名
        BjCaResult<CaStartVo> autoSignRe = bjCaService.autoSign(autoSignSignDataId, Base64.encode(originText));
        if (autoSignRe == null) {
            return null;
        }
        //endregion

        //region 3、北京CA获取带有证书的时间戳
        String signature = autoSignRe.getData().getSignResult();
        String timestampWithCert = bjCaService.createAndGetTssInfo(Base64.encode(originText), signature);
        if (timestampWithCert == null) {
            return null;
        }
        //endregion

        //region 4、返回结果
        CaResultVo caResultVo = new CaResultVo();
        caResultVo.setOriData(originText);
        caResultVo.setOriDataBase64(Base64.encode(originText));
        caResultVo.setSignDataId(autoSignSignDataId);//接口1：出参，需要再手机上面签署
        caResultVo.setSignResult(signature);
        caResultVo.setSignCert(autoSignRe.getData().getSignCert());
        caResultVo.setTimeciphertext(timestampWithCert);
        //endregion
        return caResultVo;
    }

    @Override
    public int winlistCaTask(String testdateLike, Integer limit) {
        //方法计算执行时间
        StopWatch sw = new StopWatch();

        AtomicInteger successNum = new AtomicInteger();
        sw.start("任务1：获取待处理列表");
        List<LasSapCadataWatingSignVo> watingSignVos = lasSapSampleregService.selectWaitingCaSignList(testdateLike, limit);
        sw.stop();

        sw.start("任务2：多线程执行任务");
        CountDownLatch latch = new CountDownLatch(watingSignVos.size()); // 总共等待的任务
        for (LasSapCadataWatingSignVo vo : watingSignVos) {
            AtomicInteger i = new AtomicInteger();
            executorService.execute(() -> {
               try {
                   log.debug("开始winlistCaTask， index = {}", i.incrementAndGet());
                   String originText = getWinLisCaOriginText(vo.getTestdate(), vo.getMachineid(), vo.getSampleid());
                   CaResultVo caResultVo = generateBjCaInfo(vo.getTestdate(), vo.getMachineid(), vo.getSampleid(), autoSignSignDataId);
                   if (StrUtil.isEmpty(originText) || caResultVo == null) {
                       return;
                   }
                   int result = lasSapSampleregService.insertLasSapCaData(vo, caResultVo);
                   successNum.addAndGet(result);
               } finally {
                   latch.countDown(); //计数，减1
               }
            });
        }

        try {
            latch.await(); // 等待计数为0后再解除阻塞
        } catch (Exception e) {
           log.error("多线程等待异常：" + e.getMessage());
        }
        sw.stop();
        
        log.info("【主线程】所有的任务都到执行，开车走人，去下一个景点购物消费。");
        log.info("多线程执行winlis补偿签名完成，统计耗时:");
        log.info(sw.prettyPrint());
        log.info(sw.getTotalTimeSeconds() + "");
        log.info(sw.getLastTaskName());
        log.info(sw.getLastTaskInfo() + "");
        log.info(sw.getTaskCount() + "");
        return successNum.get();
    }

    private String strDef(String str) {
        if ("null".equalsIgnoreCase(str)) {
            return "";
        }
        return StrUtil.emptyToDefault(str, "");
    }

    private String strDef(Long str) {
       if (str == null) {
           return "";
       }
       return str.toString();
    }
}

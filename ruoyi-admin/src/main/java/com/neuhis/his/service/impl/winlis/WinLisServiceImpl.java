package com.neuhis.his.service.impl.winlis;

import cn.hutool.core.util.StrUtil;
import com.neuhis.his.domain.vo.winlis.LasSapSampleregVo;
import com.neuhis.his.service.winlis.ILasSapSampleregService;
import com.neuhis.his.service.winlis.IWinLisService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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
    @Autowired
    private ILasSapSampleregService lasSapSampleregService;
    @Override
    public String getLisCaOriginText(String testdate, String barcode, String machineid) {
        LasSapSampleregVo regVo = lasSapSampleregService.selectLasSapSampleregVo(testdate, barcode, machineid);
        if (regVo == null) {
            return "";
        }
        List<String> items = new ArrayList<>();
        for (int i = 0; regVo.getRtResultList() != null && i < regVo.getRtResultList().size(); i++) {
            String srcItem = "ITEMID:IL-6" +
                    ",ITEMNAME:白介素6" +
                    ",REPORTVALUE:5" +
                    ",ORGVALUE:" +
                    ",DESCVALUE:" +
                    ",CUTOFF:" +
                    ",ODVALUE:" +
                    ",SCO:" +
                    ",MEMOVALUE:" +
                    ",ALERTEXPLAIN:" + //ALERTEXPLAIN 不存在
                    ",ALERTFLAG:5" +
                    ",AUTOCONFIRMINFO:" +
                    ",AUTOCONFIRMSIGN:" +
                    ",BARCODE:1010449586" +
                    ",Calfomula:" +
                    ",CHECKSTATE:" +
                    ",COMMTIME:2025-02-28 14:42:49" +
                    ",CONFIRMTIME:" +//CONFIRMTIME 不存在
                    ",DOTNUM:-1" +//DOTNUM 不存在
                    ",ENGNAME:bjs6" +
                    ",EXECSQN:" +//las_sap_samplereg#EXECSQN
                    ",TESTDATE:20250228" +
                    ",MACHINEID:WSW_caris200" +
                    ",HISITEMID:F00000019999" +
                    ",LOINCID:IL-6" +
                    ",SAMPLEID:9999" +
                    ",PRINTSEQ:10000" +
                    ",TESTTIME:2025-02-28 14:42:49" +
                    ",RERUNVALUE:" +
                    ",RESULTLIST:5" +
                    ",VALUESRC:" +
                    ",RERUNFLAG:" +
                    ",RANGEINFO:0--7" +
                    ",UNIT:pg/ml" +
                    ",RESULTFLAG:Normal" +
                    ",PATIENTID:" +
                    ",PATIENTTYPE:其他" +
                    ",SAMPLETYPE:血清" +
                    ",TESTMACHINEID:" +
                    ",RACKCUP:" +
                    ",PRINTROW:1" +
                    ",RANGELIMIT:" +
                    ",METHOD: ";
            items.add(srcItem);
        }
        String srcRegData = "#REG:TESTDATE:20250228" + //reg.testdate
                "|MACHINEID:WSW_caris200" +//reg.machineid
                "|SAMPLEID:9999" +//reg.sampleid
                "|BARCODE:1010449586" +//reg.barcode
                "|PATIENTTYPE:其他" +//reg.barcode
                "|PATIENTID:" +//reg.PATIENTID
                "|PATIENTNAME:田斌" +//reg.PATIENTNAME
                "|PATIENTSEX:PATIENTAGE:PATIENTAGEUNIT:" + //PATIENTSEX:女PATIENTAGE:52PATIENTAGEUNIT:岁,
                "|DEPTNAME:" +
                "|WARDNAME:" +
                "|HISITEMIDLIST:F00000019999" +
                "|HISITEMNAMELIST:[组套]白细胞介素6" +
                "|EXECSQN:F00000019999+1010449586" +
                "|ACCEPTERID:003259" +
                "|ACCEPTERNAME:郭宇" +
                "|ACCEPTTIME:2025-02-28 14:41:13" +
                "|APPROVERID:003142" +
                "|APPROVERNAME:雷杨犇" +
                "|APPROVETIME:2025-02-28 17:29:40" +
                "|BARCODEMEMO:" +
                "|BARPRTINTTIME:0001-01-01 00:00:00" + //字段单次写错了
                "|BIRTHDAY:0001-01-01|" +
                "CHECKTIME:2025-02-28 14:41:13" +
                "|COMMTIME:0001-01-01 00:00:00" + //COMMTIME 没有字段
                "|CONFIRMSTATE:1" +
                "|ALERTSTATE:0" +
                "|CONFIRMTIMELIMIT:0" + //CONFIRMTIMELIMIT 没有字段
                "|DEPTID:" +
                "|DIAGNOSIS:" +
                "|DIAGNOSISID:" +
                "|DOCTORID:" +
                "|DOCTORNAME:" +
                "|DOCTORTEL:" + //DOCTORTEL 没有字段
                "|DOCUMENTID:" +
                "|DOCUMENTTIME:0001-01-01 00:00:00" +
                "|DOCUMNETNAME:" +//字段单次写错了，documentname
                "|EMC:0" +
                "|EXECDEPTID:1044" +
                "|EXECDEPTNAME:医学检验科" +
                "|EXECSQN2:" +
                "|GROUPID:02" +
                "|GROUPNAME:" +//GROUPNAME 没有字段
                "|GROUPTEL:" +//GROUPTEL 没有字段
                "|HISITEMPRICE:43" +
                "|HOSPITALID:" +
                "|LSPTESTFORM:" +
                "|INCEPTORID:" +
                "|INCEPTORNAME:" +
                "|INCEPTTIME:2025-02-28 14:41:13" +
                "|MACHINENAME:" +//MACHINENAME 没有字段
                "|MEMO:" +
                "|MENSTRUALCYCLE:" +
                "|MIXCODE:" +
                "|NURSEID:" +
                "|NURSENAME:" +
                "|ORDERTIME:2025-02-28 14:41:13" +
                "|PASSPORTNO:" +
                "|PATIENTBEDNO:" +
                "|PATIENTID2:" +
                "|PATIENTID3:" +
                "|PATIENTIDENNO:" +
                "|PATIENTSEQ:" +
                "|PATIENTSITE:" +
                "|PATIENTRACE:" +
                "|PATIENTTEL:" +
                "|PRINTEDTIME:0001-01-01 00:00:00" +
                "|PRINTERID:" +
                "|PRINTERNAME:" +
                "|REPORTTIME:0001-01-01 00:00:00" +
                "|RESULTTIME:0001-01-01 00:00:00" +
                "|SAMPLEGETID:" +
                "|SAMPLEGETNAME:" +
                "|SAMPLEPOSITION:" +
                "|SAMPLESTATE:" +
                "|SENDERID:" +
                "|SENDERNAME:" +
                "|SENDFORMID:" +
                "|SAMPLETIME:0001-01-01 00:00:00" +
                "|SENDTIME:0001-01-01 00:00:00" +
                "|TESTTYPE:" +
                "|TESTTYPEEXTEND:" +
                "|WARDID:" +
                "|TRANSLATIONINFO:" +
                "|URINEQTY:" +
                "|WARDPHONE:" +//WARDPHONE 没有字段
                "|ISGCP:0" +
                "|ISHIGHRISK:0" +
                "|IsLSPReApproved:0" +//IsLSPReApproved 没有字段
                "|ISREJECT:0" +//ISREJECT 没有字段
                "|PRINTSTATE:0" +
                "|ACTUALITEMCOUNT:1" +
                "|AUTOCONFIRMINFO:" +
                "|BARCODE2:" +
                "|DESCVALUE:" + //DESCVALUE 没有字段
                "|EXTRAINFO:怀孕次数|^^^孕周|^^^孕周天|^^^体重|^^^多胞胎|^^^吸烟|^^^胰岛素依赖|^^^人种|^^^" + //有该字段
                "|PICTUREPATH:" +
                "|PLANITEMCOUNT:1" +
                "|RACKCUP:" +
                "|STATE:0000000000000000" +
                "|STATE2:00000000000100000000000000000000" +
                "|TESTEDITEMCOUNT:1" +
                "|SAMPLETYPE:血清" +
                "|LISMEMO:测试DESCVALUE:" +
                "|DESC1:" +
                "|DESC2:" +//DESC2 没有字段
                "|MorphologyDesc1:" +//MorphologyDesc1 没有字段
                "|MorphologyDesc2:" +//MorphologyDesc2 没有字段
                "|MorphologyDesc3:" +//MorphologyDesc3 没有字段
                "|MorphologyDesc4:" +//MorphologyDesc4 没有字段
                //"|#RESULT:ITEMID:IL-6,ITEMNAME:白介素6,REPORTVALUE:5,ORGVALUE:,DESCVALUE:,CUTOFF:,ODVALUE:,SCO:,MEMOVALUE:,ALERTEXPLAIN:,ALERTFLAG:5,AUTOCONFIRMINFO:,AUTOCONFIRMSIGN:,BARCODE:1010449586,Calfomula:,CHECKSTATE:,COMMTIME:2025-02-28 14:42:49,CONFIRMTIME:,DOTNUM:-1,ENGNAME:bjs6,EXECSQN:,TESTDATE:20250228,MACHINEID:WSW_caris200,HISITEMID:F00000019999,LOINCID:IL-6,SAMPLEID:9999,PRINTSEQ:10000,TESTTIME:2025-02-28 14:42:49,RERUNVALUE:,RESULTLIST:5,VALUESRC:,RERUNFLAG:,RANGEINFO:0--7,UNIT:pg/ml,RESULTFLAG:Normal,PATIENTID:,PATIENTTYPE:其他,SAMPLETYPE:血清,TESTMACHINEID:,RACKCUP:,PRINTROW:1,RANGELIMIT:,METHOD:" +
                "|#RESULT:" + StrUtil.join("|", items) +
                "|#APPROVER:PERSONID:003142" +//approverid
                "|PERSONNAME:" + "" +//approvername
                "|CACARDID:" + ""; //身份证号码， select t.cacardid from las_rol_person t where t.personid = '003142'
        log.info("开始生成代签名原文\n：" +
                "testdate=" + testdate + "\n"+
                "barcode=" + barcode + "\n"+
                "machineid" + machineid + "\n"+
                "生成原文：" + srcRegData);
        return srcRegData;
    }
}

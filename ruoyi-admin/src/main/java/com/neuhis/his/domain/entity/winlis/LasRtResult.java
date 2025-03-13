package com.neuhis.his.domain.entity.winlis;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 常规检验结果对象 las_rt_result
 * 
 * @author ruoyi
 * @date 2025-03-05
 */
@Setter
@Getter
public class LasRtResult extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 检验日期 */
    private String testdate;

    /** 仪器ID */
    private String machineid;

    /** 样本号 */
    private String sampleid;

    /** 项目编码 */
    private String itemid;

    /** 项目标准编码 */
    @Excel(name = "项目标准编码")
    private String loincid;

    /** 英文编码 */
    @Excel(name = "英文编码")
    private String engname;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String itemname;

    /** 打印顺序 */
    @Excel(name = "打印顺序")
    private Long printseq;

    /** 条码号 */
    @Excel(name = "条码号")
    private String barcode;

    /** 测试时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "测试时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date testtime;

    /** 报告结果 */
    @Excel(name = "报告结果")
    private String reportvalue;

    /** 重做结果 */
    @Excel(name = "重做结果")
    private String rerunvalue;

    /** 描述结果 */
    @Excel(name = "描述结果")
    private String descvalue;

    /** 结果列表 */
    @Excel(name = "结果列表")
    private String resultlist;

    /** 原始结果 */
    @Excel(name = "原始结果")
    private String orgvalue;

    /** 结果来源(见位标识表达) */
    @Excel(name = "结果来源(见位标识表达)")
    private String valuesrc;

    /** 复查标识(1:复查,0:原始) */
    @Excel(name = "复查标识(1:复查,0:原始)")
    private String rerunflag;

    /** 参考范围 */
    @Excel(name = "参考范围")
    private String rangeinfo;

    /** 检验单位 */
    @Excel(name = "检验单位")
    private String unit;

    /** 结果标识:高低,正常等. */
    @Excel(name = "结果标识:高低,正常等.")
    private String resultflag;

    /** 患者ID */
    @Excel(name = "患者ID")
    private String patientid;

    /** 患者类型 */
    @Excel(name = "患者类型")
    private String patienttype;

    /** 样本类型 */
    @Excel(name = "样本类型")
    private String sampletype;

    /** 测试仪器ID */
    @Excel(name = "测试仪器ID")
    private String testmachineid;

    /** 架号位置号 */
    @Excel(name = "架号位置号")
    private String rackcup;

    /** 收费项目编码 */
    @Excel(name = "收费项目编码")
    private String hisitemid;

    /** 项目打印行数(默认为1) */
    @Excel(name = "项目打印行数(默认为1)")
    private Long printrow;

    /** 危急值处理标识(1:已发送,2:已忽略,3:已反馈,4:已完成,5:已发现,空:未处理) */
    @Excel(name = "危急值处理标识(1:已发送,2:已忽略,3:已反馈,4:已完成,5:已发现,空:未处理)")
    private String alertflag;

    /** 危急值范围 */
    @Excel(name = "危急值范围")
    private String rangelimit;

    /** 检验中状态(对原始数据解析内容) */
    @Excel(name = "检验中状态(对原始数据解析内容)")
    private String checkstate;

    /** 结果传输时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "结果传输时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date commtime;

    /** 检验方法 */
    @Excel(name = "检验方法")
    private String method;

    /** Cutoff值(酶标) */
    @Excel(name = "Cutoff值(酶标)")
    private String cutoff;

    /** SCO值(酶标) */
    @Excel(name = "SCO值(酶标)")
    private String sco;

    /** OD值(酶标) */
    @Excel(name = "OD值(酶标)")
    private String odvalue;

    /** 备用结果列 */
    @Excel(name = "备用结果列")
    private String memovalue;

    /** 结果属性 */
    @Excel(name = "结果属性")
    private String valuepro;

    /** 自动审核标记（流水线）(0:未做审核,1:审核通过,2:审核未通过) */
    @Excel(name = "自动审核标记", readConverterExp = "流=水线")
    private String autoconfirmsign;

    /** 自动审核信息（流水线） */
    @Excel(name = "自动审核信息", readConverterExp = "流=水线")
    private String autoconfirminfo;

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("testdate", getTestdate())
            .append("machineid", getMachineid())
            .append("sampleid", getSampleid())
            .append("itemid", getItemid())
            .append("loincid", getLoincid())
            .append("engname", getEngname())
            .append("itemname", getItemname())
            .append("printseq", getPrintseq())
            .append("barcode", getBarcode())
            .append("testtime", getTesttime())
            .append("reportvalue", getReportvalue())
            .append("rerunvalue", getRerunvalue())
            .append("descvalue", getDescvalue())
            .append("resultlist", getResultlist())
            .append("orgvalue", getOrgvalue())
            .append("valuesrc", getValuesrc())
            .append("rerunflag", getRerunflag())
            .append("rangeinfo", getRangeinfo())
            .append("unit", getUnit())
            .append("resultflag", getResultflag())
            .append("patientid", getPatientid())
            .append("patienttype", getPatienttype())
            .append("sampletype", getSampletype())
            .append("testmachineid", getTestmachineid())
            .append("rackcup", getRackcup())
            .append("hisitemid", getHisitemid())
            .append("printrow", getPrintrow())
            .append("alertflag", getAlertflag())
            .append("rangelimit", getRangelimit())
            .append("checkstate", getCheckstate())
            .append("commtime", getCommtime())
            .append("method", getMethod())
            .append("cutoff", getCutoff())
            .append("sco", getSco())
            .append("odvalue", getOdvalue())
            .append("memovalue", getMemovalue())
            .append("valuepro", getValuepro())
            .append("autoconfirmsign", getAutoconfirmsign())
            .append("autoconfirminfo", getAutoconfirminfo())
            .toString();
    }
}

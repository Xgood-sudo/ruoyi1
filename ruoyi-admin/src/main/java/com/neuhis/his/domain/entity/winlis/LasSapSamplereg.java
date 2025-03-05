package com.neuhis.his.domain.entity.winlis;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)
对象 las_sap_samplereg
 * 
 * @author ruoyi
 * @date 2025-03-05
 */
@Getter
@Setter
@NoArgsConstructor
public class LasSapSamplereg extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 检验日期 */
    private String testdate;

    /** 仪器ID */
    private String machineid;

    /** 样本号 */
    private String sampleid;

    /** 条码号 */
    @Excel(name = "条码号")
    private String barcode;

    /** 患者类别 */
    @Excel(name = "患者类别")
    private String patienttype;

    /** 患者编码 */
    @Excel(name = "患者编码")
    private String patientid;

    /** 患者流水号 */
    @Excel(name = "患者流水号")
    private String patientseq;

    /** 患者姓名 */
    @Excel(name = "患者姓名")
    private String patientname;

    /** 患者性别
 */
    @Excel(name = "患者性别")
    private String patientsex;

    /** 患者年龄 */
    @Excel(name = "患者年龄")
    private String patientage;

    /** 年龄单位 */
    @Excel(name = "年龄单位")
    private String patientageunit;

    /** 患者电话 */
    @Excel(name = "患者电话")
    private String patienttel;

    /** 患者床位号 */
    @Excel(name = "患者床位号")
    private String patientbedno;

    /** 患者身份证 */
    @Excel(name = "患者身份证")
    private String patientidenno;

    /** 患者民族 */
    @Excel(name = "患者民族")
    private String patientrace;

    /** 患者居住地 */
    @Excel(name = "患者居住地")
    private String patientsite;

    /** 执行单号 */
    @Excel(name = "执行单号")
    private String execsqn;

    /** 急诊标识   0普通  1加急  2抢救 3即复 */
    @Excel(name = "急诊标识   0普通  1加急  2抢救 3即复")
    private String emc;

    /** 收费项目编码(15,171,F0001) */
    @Excel(name = "收费项目编码(15,171,F0001)")
    private String hisitemidlist;

    /** 收费项目名称列表 */
    @Excel(name = "收费项目名称列表")
    private String hisitemnamelist;

    /** 收费项目价格 */
    @Excel(name = "收费项目价格")
    private Long hisitemprice;

    /** 开立医生编码 */
    @Excel(name = "开立医生编码")
    private String doctorid;

    /** 开立医生姓名 */
    @Excel(name = "开立医生姓名")
    private String doctorname;

    /** 开立科室编码 */
    @Excel(name = "开立科室编码")
    private String deptid;

    /** 开立科室名称 */
    @Excel(name = "开立科室名称")
    private String deptname;

    /** 开立时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "开立时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date ordertime;

    /** 执行科室编码 */
    @Excel(name = "执行科室编码")
    private String execdeptid;

    /** 执行科室名称 */
    @Excel(name = "执行科室名称")
    private String execdeptname;

    /** 患者病区编码 */
    @Excel(name = "患者病区编码")
    private String wardid;

    /** 患者病区名称 */
    @Excel(name = "患者病区名称")
    private String wardname;

    /** 样本类型 */
    @Excel(name = "样本类型")
    private String sampletype;

    /** 24小时尿量 */
    @Excel(name = "24小时尿量")
    private String urineqty;

    /** 标本状态 */
    @Excel(name = "标本状态")
    private String samplestate;

    /** 标本采集部位 */
    @Excel(name = "标本采集部位")
    private String sampleposition;

    /** 医生诊断 */
    @Excel(name = "医生诊断")
    private String diagnosis;

    /** 核准标识.0:未核准,1:核准,2:取消核准,3:待查.4.初审.5:封存 */
    @Excel(name = "核准标识.0:未核准,1:核准,2:取消核准,3:待查.4.初审.5:封存")
    private String confirmstate;

    /** 打印标识:0:未打印,1:已打印 */
    @Excel(name = "打印标识:0:未打印,1:已打印")
    private String printstate;

    /** 危急值状态:0:否,1:是 */
    @Excel(name = "危急值状态:0:否,1:是")
    private String alertstate;

    /** 1  患者信息来源.2  费用状态
.3  是否为智能核准(自动核准)
.4  信息发送标识(可以考虑为短信平台提供).
5  双向系统复查标识.6  条码是否人工组合.7  外部系统数据已处理标识 */
    @Excel(name = "1  患者信息来源.2  费用状态 .3  是否为智能核准(自动核准) .4  信息发送标识(可以考虑为短信平台提供). 5  双向系统复查标识.6  条码是否人工组合.7  外部系统数据已处理标识")
    private String state;

    /** 检验类型 */
    @Excel(name = "检验类型")
    private String testtype;

    /** 小组编码 */
    @Excel(name = "小组编码")
    private String groupid;

    /** 条码打印人编码 */
    @Excel(name = "条码打印人编码")
    private String nurseid;

    /** 条码打印人名称 */
    @Excel(name = "条码打印人名称")
    private String nursename;

    /** 采样时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "采样时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date sampletime;

    /** 送检员编码 */
    @Excel(name = "送检员编码")
    private String senderid;

    /** 送检员名称 */
    @Excel(name = "送检员名称")
    private String sendername;

    /** 送检员接收时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "送检员接收时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date sendtime;

    /** 送检单编码 */
    @Excel(name = "送检单编码")
    private String sendformid;

    /** 检验科接收人编码 */
    @Excel(name = "检验科接收人编码")
    private String inceptorid;

    /** 检验科接收人姓名 */
    @Excel(name = "检验科接收人姓名")
    private String inceptorname;

    /** 检验科接收时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "检验科接收时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date incepttime;

    /** 标本核收者编码 */
    @Excel(name = "标本核收者编码")
    private String accepterid;

    /** 标本核收者名称 */
    @Excel(name = "标本核收者名称")
    private String acceptername;

    /** 标本核收时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "标本核收时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date accepttime;

    /** 标本核准者编码 */
    @Excel(name = "标本核准者编码")
    private String approverid;

    /** 标本核准者姓名 */
    @Excel(name = "标本核准者姓名")
    private String approvername;

    /** 标本核准时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "标本核准时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvetime;

    /** 备注 */
    @Excel(name = "备注")
    private String memo;

    /** 样本位置信息 */
    @Excel(name = "样本位置信息")
    private String rackcup;

    /** 检验单打印时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "检验单打印时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date printedtime;

    /** 检验单打印者编码 */
    @Excel(name = "检验单打印者编码")
    private String printerid;

    /** 检验单打印者姓名 */
    @Excel(name = "检验单打印者姓名")
    private String printername;

    /** 测试时间(后台更新) */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "测试时间(后台更新)", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checktime;

    /** 结果时间(后台更新) */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "结果时间(后台更新)", width = 30, dateFormat = "yyyy-MM-dd")
    private Date resulttime;

    /** 医院编码(名称) */
    @Excel(name = "医院编码(名称)")
    private String hospitalid;

    /** 第二样本号 */
    @Excel(name = "第二样本号")
    private String sampleid2;

    /** LIS备注信息 */
    @Excel(name = "LIS备注信息")
    private String lismemo;

    /** 出生日期(YYYY-MM-DD) */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "出生日期(YYYY-MM-DD)", width = 30, dateFormat = "yyyy-MM-dd")
    private Date birthday;

    /** 高级患者信息(唐氏相关信息) */
    @Excel(name = "高级患者信息(唐氏相关信息)")
    private String extrainfo;

    /** 应测项目数量 */
    @Excel(name = "应测项目数量")
    private Long planitemcount;

    /** 实测项目数量 */
    @Excel(name = "实测项目数量")
    private Long actualitemcount;

    /** 已经测试项目数量 */
    @Excel(name = "已经测试项目数量")
    private Long testeditemcount;

    /** 是否高危患者 */
    @Excel(name = "是否高危患者")
    private String ishighrisk;

    /** 是否药物临床试验(0:否,1:是) */
    @Excel(name = "是否药物临床试验(0:否,1:是)")
    private String isgcp;

    /** 原始条码 */
    @Excel(name = "原始条码")
    private String barcode2;

    /** 条码打印时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "条码打印时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date barprinttime;

    /** 归档时间(初审时间) */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "归档时间(初审时间)", width = 30, dateFormat = "yyyy-MM-dd")
    private Date documenttime;

    /** 归档人ID */
    @Excel(name = "归档人ID")
    private String documentid;

    /** 归档人姓名 */
    @Excel(name = "归档人姓名")
    private String documentname;

    /** 预计报告时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "预计报告时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reporttime;

    /** 采样人名称 */
    @Excel(name = "采样人名称")
    private String samplegetname;

    /** 采样人编码 */
    @Excel(name = "采样人编码")
    private String samplegetid;

    /** 位标识2 */
    @Excel(name = "位标识2")
    private String state2;

    /** LSP检验单上传 */
    @Excel(name = "LSP检验单上传")
    private String lsptestform;

    /** 执行单号2 */
    @Excel(name = "执行单号2")
    private String execsqn2;

    /** 诊断编码 */
    @Excel(name = "诊断编码")
    private String diagnosisid;

    /** 患者编码2 */
    @Excel(name = "患者编码2")
    private String patientid2;

    /** 患者编码3 */
    @Excel(name = "患者编码3")
    private String patientid3;

    /** 患者更多信息 */
    @Excel(name = "患者更多信息")
    private String patientinfo;

    /** 自动审核信息（流水线） */
    @Excel(name = "自动审核信息", readConverterExp = "流=水线")
    private String autoconfirminfo;

    /** 条码备注 */
    @Excel(name = "条码备注")
    private String barcodememo;

    /** 第三方体检读取结果标识,las_com_sqllocal表中增加本地sql */
    @Excel(name = "第三方体检读取结果标识,las_com_sqllocal表中增加本地sql")
    private String tjflag;

    /** 生理周期 */
    @Excel(name = "生理周期")
    private String menstrualcycle;

    /** 译文信息 */
    @Excel(name = "译文信息")
    private String translationinfo;

    /** 混样单号 */
    @Excel(name = "混样单号")
    private String mixcode;

    /** 护照号 */
    @Excel(name = "护照号")
    private String passportno;

    /** 患者英文姓名 */
    @Excel(name = "患者英文姓名")
    private String patientnameen;
}

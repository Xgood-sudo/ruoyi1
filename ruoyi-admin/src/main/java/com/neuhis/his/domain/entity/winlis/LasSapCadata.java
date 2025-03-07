package com.neuhis.his.domain.entity.winlis;

import java.util.Date;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * CA签名信息
  对通过数字签名完成的数据进行保存对象 las_sap_cadata
 * 
 * @author ruoyi
 * @date 2025-03-07
 */
public class LasSapCadata extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 签名时间 */
    private Date catime;

    /** 检验日期 */
    private String testdate;

    /** 仪器ID */
    private String machineid;

    /** 样本号 */
    private String sampleid;

    /** 条码号 */
    @Excel(name = "条码号")
    private String barcode;

    /** 原始数据 */
    @Excel(name = "原始数据")
    private String srcdata;

    /** CA数据 */
    @Excel(name = "CA数据")
    private String caclobdata;

    /** CA原始数据 */
    @Excel(name = "CA原始数据")
    private String srcclobdata;

    /** CAID */
    @Excel(name = "CAID")
    private String caid;

    public void setCatime(Date catime) 
    {
        this.catime = catime;
    }

    public Date getCatime() 
    {
        return catime;
    }

    public void setTestdate(String testdate) 
    {
        this.testdate = testdate;
    }

    public String getTestdate() 
    {
        return testdate;
    }

    public void setMachineid(String machineid) 
    {
        this.machineid = machineid;
    }

    public String getMachineid() 
    {
        return machineid;
    }

    public void setSampleid(String sampleid) 
    {
        this.sampleid = sampleid;
    }

    public String getSampleid() 
    {
        return sampleid;
    }

    public void setBarcode(String barcode) 
    {
        this.barcode = barcode;
    }

    public String getBarcode() 
    {
        return barcode;
    }

    public void setSrcdata(String srcdata) 
    {
        this.srcdata = srcdata;
    }

    public String getSrcdata() 
    {
        return srcdata;
    }

    public void setCaclobdata(String caclobdata) 
    {
        this.caclobdata = caclobdata;
    }

    public String getCaclobdata() 
    {
        return caclobdata;
    }

    public void setSrcclobdata(String srcclobdata) 
    {
        this.srcclobdata = srcclobdata;
    }

    public String getSrcclobdata() 
    {
        return srcclobdata;
    }

    public void setCaid(String caid) 
    {
        this.caid = caid;
    }

    public String getCaid() 
    {
        return caid;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("catime", getCatime())
            .append("testdate", getTestdate())
            .append("machineid", getMachineid())
            .append("sampleid", getSampleid())
            .append("barcode", getBarcode())
            .append("srcdata", getSrcdata())
            .append("caclobdata", getCaclobdata())
            .append("srcclobdata", getSrcclobdata())
            .append("caid", getCaid())
            .toString();
    }
}

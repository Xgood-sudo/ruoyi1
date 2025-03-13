package com.neuhis.his.domain.entity;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 压疮评分记录对象 his_pda_psr_rating_record
 * 
 * @author zhangbin
 * @date 2024-03-12
 */
public class HisPdaPsrRatingRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 评分记录ID */
    private String ratingRecordId;

    /** 科室编码 */
    @Excel(name = "科室编码")
    private String deptCode;

    /** 科室名称 */
    @Excel(name = "科室名称")
    private String deptName;

    /** 病区编码 */
    @Excel(name = "病区编码")
    private String nurseCellCode;

    /** 病区名称 */
    @Excel(name = "病区名称")
    private String nurseCellName;

    /** 住院号 */
    @Excel(name = "住院号")
    private String inpatientNo;

    /** 患者姓名 */
    @Excel(name = "患者姓名")
    private String patientName;

    /** 评分日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "评分日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date ratingDate;

    /** 评分 */
    @Excel(name = "评分")
    private BigDecimal rating;

    /**  */
    private String measure;

    /**  */
    private String ratingType;

    /**  */
    private String ratingResources;

    /**  */
    private String signPersonName;

    /**  */
    private BigDecimal minPointNoting;

    /**  */
    private String operCode;

    /**  */
    private String operName;

    /**  */
    private Date operTime;

    /**  */
    private String bedNo;

    /**  */
    private String operNurseCellCode;

    /**  */
    private String operNurseCellName;

    /**  */
    private String operDeptCode;

    /**  */
    private String operDeptName;

    /**  */
    private String ratingTypeId;

    /**  */
    private String recordId;

    public void setRatingRecordId(String ratingRecordId) 
    {
        this.ratingRecordId = ratingRecordId;
    }

    public String getRatingRecordId() 
    {
        return ratingRecordId;
    }
    public void setDeptCode(String deptCode) 
    {
        this.deptCode = deptCode;
    }

    public String getDeptCode() 
    {
        return deptCode;
    }
    public void setDeptName(String deptName) 
    {
        this.deptName = deptName;
    }

    public String getDeptName() 
    {
        return deptName;
    }
    public void setNurseCellCode(String nurseCellCode) 
    {
        this.nurseCellCode = nurseCellCode;
    }

    public String getNurseCellCode() 
    {
        return nurseCellCode;
    }
    public void setNurseCellName(String nurseCellName) 
    {
        this.nurseCellName = nurseCellName;
    }

    public String getNurseCellName() 
    {
        return nurseCellName;
    }
    public void setInpatientNo(String inpatientNo) 
    {
        this.inpatientNo = inpatientNo;
    }

    public String getInpatientNo() 
    {
        return inpatientNo;
    }
    public void setPatientName(String patientName) 
    {
        this.patientName = patientName;
    }

    public String getPatientName() 
    {
        return patientName;
    }
    public void setRatingDate(Date ratingDate) 
    {
        this.ratingDate = ratingDate;
    }

    public Date getRatingDate() 
    {
        return ratingDate;
    }
    public void setRating(BigDecimal rating) 
    {
        this.rating = rating;
    }

    public BigDecimal getRating() 
    {
        return rating;
    }
    public void setMeasure(String measure) 
    {
        this.measure = measure;
    }

    public String getMeasure() 
    {
        return measure;
    }
    public void setRatingType(String ratingType) 
    {
        this.ratingType = ratingType;
    }

    public String getRatingType() 
    {
        return ratingType;
    }
    public void setRatingResources(String ratingResources) 
    {
        this.ratingResources = ratingResources;
    }

    public String getRatingResources() 
    {
        return ratingResources;
    }
    public void setSignPersonName(String signPersonName) 
    {
        this.signPersonName = signPersonName;
    }

    public String getSignPersonName() 
    {
        return signPersonName;
    }
    public void setMinPointNoting(BigDecimal minPointNoting) 
    {
        this.minPointNoting = minPointNoting;
    }

    public BigDecimal getMinPointNoting() 
    {
        return minPointNoting;
    }
    public void setOperCode(String operCode) 
    {
        this.operCode = operCode;
    }

    public String getOperCode() 
    {
        return operCode;
    }
    public void setOperName(String operName) 
    {
        this.operName = operName;
    }

    public String getOperName() 
    {
        return operName;
    }
    public void setOperTime(Date operTime) 
    {
        this.operTime = operTime;
    }

    public Date getOperTime() 
    {
        return operTime;
    }
    public void setBedNo(String bedNo) 
    {
        this.bedNo = bedNo;
    }

    public String getBedNo() 
    {
        return bedNo;
    }
    public void setOperNurseCellCode(String operNurseCellCode) 
    {
        this.operNurseCellCode = operNurseCellCode;
    }

    public String getOperNurseCellCode() 
    {
        return operNurseCellCode;
    }
    public void setOperNurseCellName(String operNurseCellName) 
    {
        this.operNurseCellName = operNurseCellName;
    }

    public String getOperNurseCellName() 
    {
        return operNurseCellName;
    }
    public void setOperDeptCode(String operDeptCode) 
    {
        this.operDeptCode = operDeptCode;
    }

    public String getOperDeptCode() 
    {
        return operDeptCode;
    }
    public void setOperDeptName(String operDeptName) 
    {
        this.operDeptName = operDeptName;
    }

    public String getOperDeptName() 
    {
        return operDeptName;
    }
    public void setRatingTypeId(String ratingTypeId) 
    {
        this.ratingTypeId = ratingTypeId;
    }

    public String getRatingTypeId() 
    {
        return ratingTypeId;
    }
    public void setRecordId(String recordId) 
    {
        this.recordId = recordId;
    }

    public String getRecordId() 
    {
        return recordId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ratingRecordId", getRatingRecordId())
            .append("deptCode", getDeptCode())
            .append("deptName", getDeptName())
            .append("nurseCellCode", getNurseCellCode())
            .append("nurseCellName", getNurseCellName())
            .append("inpatientNo", getInpatientNo())
            .append("patientName", getPatientName())
            .append("ratingDate", getRatingDate())
            .append("rating", getRating())
            .append("measure", getMeasure())
            .append("ratingType", getRatingType())
            .append("ratingResources", getRatingResources())
            .append("signPersonName", getSignPersonName())
            .append("minPointNoting", getMinPointNoting())
            .append("operCode", getOperCode())
            .append("operName", getOperName())
            .append("operTime", getOperTime())
            .append("remark", getRemark())
            .append("bedNo", getBedNo())
            .append("operNurseCellCode", getOperNurseCellCode())
            .append("operNurseCellName", getOperNurseCellName())
            .append("operDeptCode", getOperDeptCode())
            .append("operDeptName", getOperDeptName())
            .append("ratingTypeId", getRatingTypeId())
            .append("recordId", getRecordId())
            .toString();
    }
}

package com.ruoyi.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Min;

/**
 * 给排水项目对象 ws_mng_project
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
public class WsMngProject extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 创建日期 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "创建日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtCreate;

    /** 修改日期 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "修改日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtModified;

    /** 创建人id */
    @Excel(name = "创建人id")
    private String creatorId;

    /** 创建人名称 */
    @Excel(name = "创建人名称")
    private String creatorName;

    /** 修改人id */
    @Excel(name = "修改人id")
    private String modifierId;

    /** 修改人名称 */
    @Excel(name = "修改人名称")
    private String modifierName;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String projectName;

    /** 项目号 */
    @Excel(name = "项目号")
    private String projectNo;

    /** 项目阶段 */
    @Excel(name = "项目阶段")
    private String projectStage;

    /** 单元号 */
    @Excel(name = "单元号")
    private String unitNo;

    /** 单元名称 */
    @Excel(name = "单元名称")
    private String unitName;

    /** 项目类型 */
    @Excel(name = "项目类型")
    private String projectType;

    /** 单体号 */
    @Excel(name = "单体号")
    private String monomerNo;

    /** 单体名称 */
    @Excel(name = "单体名称")
    private String monomerName;

    /** 负责人id */
    @Excel(name = "负责人id")
    private String ownerId;

    /** 负责人名称 */
    @Excel(name = "负责人名称")
    private String ownerName;

    /** 负责人工日 */
    @Excel(name = "负责人工日")
    @NotNull(message = "负责��工日不能为空")
    @Min(value = 0, message = "负责人工日不能小于0")
    private Integer ownerWorkday;

    /** 制图人id */
    @Excel(name = "制图人id")
    private String mapMakerId;

    /** 制图人名称 */
    @Excel(name = "制图人名称")
    private String mapMakerName;

    /** 制图人工日 */
    @Excel(name = "制图人工日")
    @NotNull(message = "制图人工日不能为空")
    @Min(value = 0, message = "制图人工日不能小于0")
    private Integer mapMakerWorkday;

    /** 设计人id */
    @Excel(name = "设计人id")
    private String designerId;

    /** 设计人名称 */
    @Excel(name = "设计人名称")
    private String designerName;

    /** 设计人工日 */
    @Excel(name = "设计人工日")
    @NotNull(message = "设计人工日不能为空")
    @Min(value = 0, message = "设计人工日不能小于0")
    private Integer designerWorkday;

    /** 校对人id */
    @Excel(name = "校对人id")
    private String proofReaderId;

    /** 校对人名称 */
    @Excel(name = "校对人名称")
    private String proofReaderName;

    /** 校对人工日 */
    @Excel(name = "校对人工日")
    @NotNull(message = "校对人工日不能为空")
    @Min(value = 0, message = "校对人工日不能小于0")
    private Integer proofReaderWorkday;

    /** 审核人id */
    @Excel(name = "审核人id")
    private String reviewerId;

    /** 审核人名称 */
    @Excel(name = "审核人名称")
    private String reviewerName;

    /** 审核人工日 */
    @Excel(name = "审核人工日")
    @NotNull(message = "审核人工日不能为空")
    @Min(value = 0, message = "审核人工日不能小于0")
    private Integer reviewerWorkday;

    /** 总工日 */
    @Excel(name = "总工日")
    private BigDecimal totalWorkday;

    /** 人力安排时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "人力安排时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date arrangeStaffTime;

    /** 质检日期 */
    @Excel(name = "质检日期")
    private String qualityInspectDate;

    /** 设计成品1 */
    @Excel(name = "设计成品1")
    private String designProductOne;

    /** 设计成品2 */
    @Excel(name = "设计成品2")
    private String designProductTwo;

    /** 设计文件 */
    @Excel(name = "设计文件")
    private String designFile;

    /** 接收委托1 */
    @Excel(name = "接收委托1")
    private String acceptCommissionOne;

    /** 接收委托2 */
    @Excel(name = "接收委托2")
    private String acceptCommissionTwo;

    /** 提出委托1 */
    @Excel(name = "提出委托1")
    private String submitCommissionOne;

    /** 提出委托2 */
    @Excel(name = "提出委托2")
    private String submitCommissionTwo;

    /** 白图 */
    @Excel(name = "白图")
    private String whiteDrawing;

    /** 状态: PROCESSING|COMPLETED */
    @Excel(name = "状态: PROCESSING|COMPLETED")
    private String status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setGmtCreate(Date gmtCreate) 
    {
        this.gmtCreate = gmtCreate;
    }

    public Date getGmtCreate() 
    {
        return gmtCreate;
    }

    public void setGmtModified(Date gmtModified) 
    {
        this.gmtModified = gmtModified;
    }

    public Date getGmtModified() 
    {
        return gmtModified;
    }

    public void setCreatorId(String creatorId) 
    {
        this.creatorId = creatorId;
    }

    public String getCreatorId() 
    {
        return creatorId;
    }

    public void setCreatorName(String creatorName) 
    {
        this.creatorName = creatorName;
    }

    public String getCreatorName() 
    {
        return creatorName;
    }

    public void setModifierId(String modifierId) 
    {
        this.modifierId = modifierId;
    }

    public String getModifierId() 
    {
        return modifierId;
    }

    public void setModifierName(String modifierName) 
    {
        this.modifierName = modifierName;
    }

    public String getModifierName() 
    {
        return modifierName;
    }

    public void setProjectName(String projectName) 
    {
        this.projectName = projectName;
    }

    public String getProjectName() 
    {
        return projectName;
    }

    public void setProjectNo(String projectNo) 
    {
        this.projectNo = projectNo;
    }

    public String getProjectNo() 
    {
        return projectNo;
    }

    public void setProjectStage(String projectStage) 
    {
        this.projectStage = projectStage;
    }

    public String getProjectStage() 
    {
        return projectStage;
    }

    public void setUnitNo(String unitNo) 
    {
        this.unitNo = unitNo;
    }

    public String getUnitNo() 
    {
        return unitNo;
    }

    public void setUnitName(String unitName) 
    {
        this.unitName = unitName;
    }

    public String getUnitName() 
    {
        return unitName;
    }

    public void setProjectType(String projectType) 
    {
        this.projectType = projectType;
    }

    public String getProjectType() 
    {
        return projectType;
    }

    public void setMonomerNo(String monomerNo) 
    {
        this.monomerNo = monomerNo;
    }

    public String getMonomerNo() 
    {
        return monomerNo;
    }

    public void setMonomerName(String monomerName) 
    {
        this.monomerName = monomerName;
    }

    public String getMonomerName() 
    {
        return monomerName;
    }

    public void setOwnerId(String ownerId) 
    {
        this.ownerId = ownerId;
    }

    public String getOwnerId() 
    {
        return ownerId;
    }

    public void setOwnerName(String ownerName) 
    {
        this.ownerName = ownerName;
    }

    public String getOwnerName() 
    {
        return ownerName;
    }

    public void setOwnerWorkday(Integer ownerWorkday) 
    {
        this.ownerWorkday = ownerWorkday;
    }

    public Integer getOwnerWorkday() 
    {
        return ownerWorkday;
    }

    public void setMapMakerId(String mapMakerId) 
    {
        this.mapMakerId = mapMakerId;
    }

    public String getMapMakerId() 
    {
        return mapMakerId;
    }

    public void setMapMakerName(String mapMakerName) 
    {
        this.mapMakerName = mapMakerName;
    }

    public String getMapMakerName() 
    {
        return mapMakerName;
    }

    public void setMapMakerWorkday(Integer mapMakerWorkday) 
    {
        this.mapMakerWorkday = mapMakerWorkday;
    }

    public Integer getMapMakerWorkday() 
    {
        return mapMakerWorkday;
    }

    public void setDesignerId(String designerId) 
    {
        this.designerId = designerId;
    }

    public String getDesignerId() 
    {
        return designerId;
    }

    public void setDesignerName(String designerName) 
    {
        this.designerName = designerName;
    }

    public String getDesignerName() 
    {
        return designerName;
    }

    public void setDesignerWorkday(Integer designerWorkday) 
    {
        this.designerWorkday = designerWorkday;
    }

    public Integer getDesignerWorkday() 
    {
        return designerWorkday;
    }

    public void setProofReaderId(String proofReaderId) 
    {
        this.proofReaderId = proofReaderId;
    }

    public String getProofReaderId() 
    {
        return proofReaderId;
    }

    public void setProofReaderName(String proofReaderName) 
    {
        this.proofReaderName = proofReaderName;
    }

    public String getProofReaderName() 
    {
        return proofReaderName;
    }

    public void setProofReaderWorkday(Integer proofReaderWorkday) 
    {
        this.proofReaderWorkday = proofReaderWorkday;
    }

    public Integer getProofReaderWorkday() 
    {
        return proofReaderWorkday;
    }

    public void setReviewerId(String reviewerId) 
    {
        this.reviewerId = reviewerId;
    }

    public String getReviewerId() 
    {
        return reviewerId;
    }

    public void setReviewerName(String reviewerName) 
    {
        this.reviewerName = reviewerName;
    }

    public String getReviewerName() 
    {
        return reviewerName;
    }

    public void setReviewerWorkday(Integer reviewerWorkday) 
    {
        this.reviewerWorkday = reviewerWorkday;
    }

    public Integer getReviewerWorkday() 
    {
        return reviewerWorkday;
    }

    public void setTotalWorkday(BigDecimal totalWorkday) 
    {
        this.totalWorkday = totalWorkday;
    }

    public BigDecimal getTotalWorkday() 
    {
        return totalWorkday;
    }

    public void setArrangeStaffTime(Date arrangeStaffTime) 
    {
        this.arrangeStaffTime = arrangeStaffTime;
    }

    public Date getArrangeStaffTime() 
    {
        return arrangeStaffTime;
    }

    public void setQualityInspectDate(String qualityInspectDate) 
    {
        this.qualityInspectDate = qualityInspectDate;
    }

    public String getQualityInspectDate() 
    {
        return qualityInspectDate;
    }

    public void setDesignProductOne(String designProductOne) 
    {
        this.designProductOne = designProductOne;
    }

    public String getDesignProductOne() 
    {
        return designProductOne;
    }

    public void setDesignProductTwo(String designProductTwo) 
    {
        this.designProductTwo = designProductTwo;
    }

    public String getDesignProductTwo() 
    {
        return designProductTwo;
    }

    public void setDesignFile(String designFile) 
    {
        this.designFile = designFile;
    }

    public String getDesignFile() 
    {
        return designFile;
    }

    public void setAcceptCommissionOne(String acceptCommissionOne) 
    {
        this.acceptCommissionOne = acceptCommissionOne;
    }

    public String getAcceptCommissionOne() 
    {
        return acceptCommissionOne;
    }

    public void setAcceptCommissionTwo(String acceptCommissionTwo) 
    {
        this.acceptCommissionTwo = acceptCommissionTwo;
    }

    public String getAcceptCommissionTwo() 
    {
        return acceptCommissionTwo;
    }

    public void setSubmitCommissionOne(String submitCommissionOne) 
    {
        this.submitCommissionOne = submitCommissionOne;
    }

    public String getSubmitCommissionOne() 
    {
        return submitCommissionOne;
    }

    public void setSubmitCommissionTwo(String submitCommissionTwo) 
    {
        this.submitCommissionTwo = submitCommissionTwo;
    }

    public String getSubmitCommissionTwo() 
    {
        return submitCommissionTwo;
    }

    public void setWhiteDrawing(String whiteDrawing) 
    {
        this.whiteDrawing = whiteDrawing;
    }

    public String getWhiteDrawing() 
    {
        return whiteDrawing;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("gmtCreate", getGmtCreate())
            .append("gmtModified", getGmtModified())
            .append("creatorId", getCreatorId())
            .append("creatorName", getCreatorName())
            .append("modifierId", getModifierId())
            .append("modifierName", getModifierName())
            .append("projectName", getProjectName())
            .append("projectNo", getProjectNo())
            .append("projectStage", getProjectStage())
            .append("unitNo", getUnitNo())
            .append("unitName", getUnitName())
            .append("projectType", getProjectType())
            .append("monomerNo", getMonomerNo())
            .append("monomerName", getMonomerName())
            .append("ownerId", getOwnerId())
            .append("ownerName", getOwnerName())
            .append("ownerWorkday", getOwnerWorkday())
            .append("mapMakerId", getMapMakerId())
            .append("mapMakerName", getMapMakerName())
            .append("mapMakerWorkday", getMapMakerWorkday())
            .append("designerId", getDesignerId())
            .append("designerName", getDesignerName())
            .append("designerWorkday", getDesignerWorkday())
            .append("proofReaderId", getProofReaderId())
            .append("proofReaderName", getProofReaderName())
            .append("proofReaderWorkday", getProofReaderWorkday())
            .append("reviewerId", getReviewerId())
            .append("reviewerName", getReviewerName())
            .append("reviewerWorkday", getReviewerWorkday())
            .append("totalWorkday", getTotalWorkday())
            .append("arrangeStaffTime", getArrangeStaffTime())
            .append("qualityInspectDate", getQualityInspectDate())
            .append("designProductOne", getDesignProductOne())
            .append("designProductTwo", getDesignProductTwo())
            .append("designFile", getDesignFile())
            .append("acceptCommissionOne", getAcceptCommissionOne())
            .append("acceptCommissionTwo", getAcceptCommissionTwo())
            .append("submitCommissionOne", getSubmitCommissionOne())
            .append("submitCommissionTwo", getSubmitCommissionTwo())
            .append("whiteDrawing", getWhiteDrawing())
            .append("status", getStatus())
            .toString();
    }
}

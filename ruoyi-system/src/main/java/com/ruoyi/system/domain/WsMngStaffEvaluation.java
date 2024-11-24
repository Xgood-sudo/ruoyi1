package com.ruoyi.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 员工周期评估对象 ws_mng_staff_evaluation
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
public class WsMngStaffEvaluation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 创建日期 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "创建日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtCreate;

    /** 修改日期 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "修改日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtModified;

    /** 创建人ID */
    @Excel(name = "创建人ID")
    private String creatorId;

    /** 创建人名称 */
    @Excel(name = "创建人名称")
    private String creatorName;

    /** 评估标题 */
    @Excel(name = "评估标题")
    private String evaluationTitle;

    /** 统计开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "统计开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startTime;

    /** 统计结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "统计结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endTime;

    /** 评估结果明细 */
    @Excel(name = "评估结果明细")
    private String evaluationDetail;

    /** 涉及项目列表 */
    @Excel(name = "涉及项目列表")
    private String evaluateProjectList;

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

    public void setEvaluationTitle(String evaluationTitle) 
    {
        this.evaluationTitle = evaluationTitle;
    }

    public String getEvaluationTitle() 
    {
        return evaluationTitle;
    }

    public void setStartTime(Date startTime) 
    {
        this.startTime = startTime;
    }

    public Date getStartTime() 
    {
        return startTime;
    }

    public void setEndTime(Date endTime) 
    {
        this.endTime = endTime;
    }

    public Date getEndTime() 
    {
        return endTime;
    }

    public void setEvaluationDetail(String evaluationDetail) 
    {
        this.evaluationDetail = evaluationDetail;
    }

    public String getEvaluationDetail() 
    {
        return evaluationDetail;
    }

    public void setEvaluateProjectList(String evaluateProjectList) 
    {
        this.evaluateProjectList = evaluateProjectList;
    }

    public String getEvaluateProjectList() 
    {
        return evaluateProjectList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("gmtCreate", getGmtCreate())
            .append("gmtModified", getGmtModified())
            .append("creatorId", getCreatorId())
            .append("creatorName", getCreatorName())
            .append("evaluationTitle", getEvaluationTitle())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("evaluationDetail", getEvaluationDetail())
            .append("evaluateProjectList", getEvaluateProjectList())
            .toString();
    }
}

package com.ruoyi.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 员工对象 ws_mng_staff
 * 
 * @author ruoyi
 * @date 2024-11-14
 */
public class WsMngStaff extends BaseEntity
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

    /** 员工账号名称 */
    @Excel(name = "员工账号名称")
    private String staffAccount;

    /** 员工真实名称 */
    @Excel(name = "员工真实名称")
    private String staffName;

    /** 登录密码 */
    @Excel(name = "登录密码")
    private String password;

    /** 员工角色 (管理员/质检工程师/普通员工) */
    @Excel(name = "员工角色 (管理员/质检工程师/普通员工)")
    private String staffRole;

    /** 状态 (NORMAL/INVALID) */
    @Excel(name = "状态 (NORMAL/INVALID)")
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

    public void setStaffAccount(String staffAccount) 
    {
        this.staffAccount = staffAccount;
    }

    public String getStaffAccount() 
    {
        return staffAccount;
    }

    public void setStaffName(String staffName) 
    {
        this.staffName = staffName;
    }

    public String getStaffName() 
    {
        return staffName;
    }

    public void setPassword(String password) 
    {
        this.password = password;
    }

    public String getPassword() 
    {
        return password;
    }

    public void setStaffRole(String staffRole) 
    {
        this.staffRole = staffRole;
    }

    public String getStaffRole() 
    {
        return staffRole;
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
            .append("staffAccount", getStaffAccount())
            .append("staffName", getStaffName())
            .append("password", getPassword())
            .append("staffRole", getStaffRole())
            .append("status", getStatus())
            .toString();
    }
}

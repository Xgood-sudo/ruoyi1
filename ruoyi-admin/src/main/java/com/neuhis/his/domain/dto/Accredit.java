package com.neuhis.his.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.util.Date;

public class Accredit {


    /**  */
    private Long postId;

    /** 授权平台编码 */
    @Excel(name = "授权平台编码")
    private String postPlatformCode;

    /** 授权平台名称 */
    @Excel(name = "授权平台名称")
    private String postPlatformName;

    /** 授权平台地址 */
    @Excel(name = "授权平台地址")
    private String postPlatformUrl;

    /** 授权单位编码 */
    @Excel(name = "授权单位编码")
    private String postCompanyCode;

    /** 授权单位名称 */
    @Excel(name = "授权单位名称")
    private String postCompanyName;

    /** 授权码 */
    @Excel(name = "授权码")
    private String licenseCode;

    /** 排序 */
    @Excel(name = "排序")
    private Long postSort;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd hh24:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd hh24:mm:ss")
    private Date createTime;

    /** 创建者 */
    @Excel(name = "创建者")
    private String createBy;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd hh24:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd hh24:mm:ss")
    private Date updateTime;

    /** 更新者 */
    @Excel(name = "更新者")
    private String updateBy;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public String getPostPlatformCode() {
        return postPlatformCode;
    }

    public void setPostPlatformCode(String postPlatformCode) {
        this.postPlatformCode = postPlatformCode;
    }

    public String getPostPlatformName() {
        return postPlatformName;
    }

    public void setPostPlatformName(String postPlatformName) {
        this.postPlatformName = postPlatformName;
    }

    public String getPostCompanyCode() {
        return postCompanyCode;
    }

    public void setPostCompanyCode(String postCompanyCode) {
        this.postCompanyCode = postCompanyCode;
    }

    public String getPostCompanyName() {
        return postCompanyName;
    }

    public void setPostCompanyName(String postCompanyName) {
        this.postCompanyName = postCompanyName;
    }

    public String getLicenseCode() {
        return licenseCode;
    }

    public void setLicenseCode(String licenseCode) {
        this.licenseCode = licenseCode;
    }

    public Long getPostSort() {
        return postSort;
    }

    public void setPostSort(Long postSort) {
        this.postSort = postSort;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public Date getCreateTime() {
        return createTime;
    }


    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }


    public String getCreateBy() {
        return createBy;
    }


    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }


    public Date getUpdateTime() {
        return updateTime;
    }


    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }


    public String getUpdateBy() {
        return updateBy;
    }


    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }


    public String getRemark() {
        return remark;
    }


    public void setRemark(String remark) {
        this.remark = remark;
    }


}

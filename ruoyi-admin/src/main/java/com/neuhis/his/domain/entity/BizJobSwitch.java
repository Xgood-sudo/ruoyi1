package com.neuhis.his.domain.entity;

import lombok.Data;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 任务开关管理对象 biz_job_switch
 * 
 * @author zhangbin
 * @date 2024-05-10
 */
@Data
public class BizJobSwitch extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 开关名称 */
    @Excel(name = "开关名称")
    private String switchName;

    /**  */
    @Excel(name = "")
    private String switchCode;

    /** 是否开启，1：开启，0：未开启 */
    @Excel(name = "是否开启，1：开启，0：未开启")
    private Boolean enable;

    /**  */
    @Excel(name = "")
    private String evn;
}

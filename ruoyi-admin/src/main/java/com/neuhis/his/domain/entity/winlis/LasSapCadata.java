package com.neuhis.his.domain.entity.winlis;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * CA签名信息 对通过数字签名完成的数据进行保存对象 las_sap_cadata
 * @author ruoyi
 * @date 2025-03-07
 */
@Getter
@Setter
@NoArgsConstructor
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

    /** CA原始数据（原始数据的BASE64形式） */
    @Excel(name = "CA原始数据（原始数据的BASE64形式）")
    private String srcclobdata;

    /**
     * CA数据,形如：
     * <pre>
     * 签名结果：
     * 时间戳：
     * 证书：
     * </pre>
     */
    @Excel(name = "CA数据，包含：签名结果：、时间戳：、证书：")
    private String caclobdata;

    /** CAID */
    @Excel(name = "CAID")
    private String caid;
}

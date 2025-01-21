package com.neuhis.his.domain.vo;

import com.neuhis.his.domain.entity.SearchEntity;
import com.neuhis.his.domain.entity.items.PVisit;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 急诊系统修改患者基本信息
 */
@Data
@ApiModel(value="JZComPatientInfoVO-急诊患者信息修改患者基本信息入参类", description="急诊患者信息修改患者基本信息入参类")
public class JZComPatientInfoVO {
    /**
     * 就诊卡号
     */
    @NotEmpty(message = "就诊卡号不能为空")
    @ApiModelProperty(value = "就诊卡号",required=true)
    private String cardNo;

    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名")
    private String name;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别，M：男，F：女")
    private String sexCode;

    /**
     * 证件类型
     */
    @ApiModelProperty(value = "证件类型，请参考代码表")
    private String idcardtype;

    /**
     * 身份证号
     */
    @ApiModelProperty(value = "身份证号")
    private String idenno;

    /**
     * 血型
     */
    @ApiModelProperty(value = "血型")
    private String bloodCode;

    /**
     * 职业
     */
//    private String profCode;

    /**
     * 工作单位
     */
    @ApiModelProperty(value = "联系人姓名")
    private String workHome;

    /**
     * 单位电话
     */
    @ApiModelProperty(value = "联系人姓名")
    private String workTel;

    /**
     * 单位邮编
     */
//    private String workZip;

    /**
     * 户口或家庭所在
     */
    @ApiModelProperty(value = "户口或家庭所在")
    private String home;

    /**
     * 家庭电话
     */
    @ApiModelProperty(value = "家庭电话")
    private String homeTel;

    /**
     * 户口或家庭邮政编码
     */
//    private String homeZip;

    /**
     * 籍贯
     */
    //private String district;

    /**
     * 民族
     */
    //private String nationCode;

    /**
     * 联系人姓名
     */
    @ApiModelProperty(value = "联系人姓名")
    private String linkmanName;

    /**
     * 联系人电话
     */
    @ApiModelProperty(value = "联系人电话")
    private String linkmanTel;

    /**
     * 联系人住址
     */
    @ApiModelProperty(value = "联系人住址")
    private String linkmanAdd;

    /**
     * 联系人关系
     */
    @ApiModelProperty(value = "联系人关系，请参考代码表")
    private String relaCode;

    /**
     * 婚姻状况
     */
    //private String mari;

    /**
     * 国籍
     */
    //private String counCode;

    /**
     * 药物过敏
     */
    //private String anaphyFlag;

    /**
     * 重要疾病
     */
    //private String hepatitisFlag;

    /**
     * 现住址
     */
    @ApiModelProperty(value = "现住址")
    private String nowhome;


    /**
     * 联系人身份证号码
     */
    @ApiModelProperty(value = "联系人身份证号码")
    private String linkIdeno;
}

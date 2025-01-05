package com.ruoyi.xnlmp.domain.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.annotation.Excel.Type;
import com.ruoyi.common.annotation.Excels;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.xss.Xss;
import com.ruoyi.xnlmp.domain.MpMembershipLevel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 用户对象 sys_user
 * 
 * @author ruoyi
 */
@Data
@ToString
@ApiModel(value = "专家标签对象")
public class SysUserVO extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    @Excel(name = "用户序号", type = Type.EXPORT, cellType = ColumnType.NUMERIC, prompt = "用户编号")
    private Long userId;

    /** 登录名称 */
    @ApiModelProperty("登录名称")
    private String loginName;

    /** 用户名称 */
    @ApiModelProperty("用户名称")
    private String userName;

    @ApiModelProperty("真实姓名")
    private String realName;

    /** 手机号码 */
    @ApiModelProperty("手机号码")
    private String phonenumber;

    /** 身份证号 */
    @ApiModelProperty("身份证号")
    private String iDNumber;

    /** 会员等级 */
    @ApiModelProperty("会员等级")
    private String membershipLevelId;

    /** 推荐码 */
    @Excel(name = "推荐码", cellType = ColumnType.TEXT)
    @ApiModelProperty("推荐码")
    private String referralCode;

    /** 受邀码 */
    @Excel(name = "受邀码", cellType = ColumnType.TEXT)
    @ApiModelProperty("受邀码")
    private String invitationCode;

    /** 省 */
    @Excel(name = "省", cellType = ColumnType.TEXT)
    @ApiModelProperty("省")
    private String province;

    /** 市 */
    @Excel(name = "市", cellType = ColumnType.TEXT)
    @ApiModelProperty("市")
    private String city;

    /** 县 */
    @Excel(name = "县", cellType = ColumnType.TEXT)
    @ApiModelProperty("县")
    private String county;


    /** 用户邮箱 */
    @Excel(name = "用户邮箱")
    @ApiModelProperty("用户邮箱")
    private String email;

    /** 用户性别 */
    @Excel(name = "用户性别", readConverterExp = "0=男,1=女,2=未知")
    @ApiModelProperty("用户性别")
    private String sex;

    /** 用户头像 */
    private String avatar;


    @ApiModelProperty("会员等级")
    private MpMembershipLevel mpMembershipLevel;

}

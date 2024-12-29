package com.ruoyi.system.domain.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@ApiModel(value = "用户信息")
@Data
public class UserInfoParam {

    private static final long serialVersionUID = 1L;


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

    /** 受邀码 */
    @ApiModelProperty("受邀码")
    private String invitationCode;


    /** 用户邮箱 */
    @ApiModelProperty("用户邮箱")
    private String email;

    /** 用户性别 */
    @ApiModelProperty("用户性别0=男,1=女,2=未知")
    private String sex;

    /** 用户头像 */
    @ApiModelProperty("用户头像")
    private String avatar;
    /** 省 */
    @ApiModelProperty("省")
    private String province;

    /** 市 */
    @ApiModelProperty("市")
    private String city;

    /** 县 */
    @ApiModelProperty("县")
    private String county;

}

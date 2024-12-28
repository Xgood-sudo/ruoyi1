package com.ruoyi.system.domain.param;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@ApiModel(value = "专家标签对象")
@Data
public class UserInfoParam {

    private static final long serialVersionUID = 1L;


    /** 用户名称 */
    @Excel(name = "用户名称")
    @ApiModelProperty("用户名称")
    private String userName;

    @Excel(name = "真实姓名")
    @ApiModelProperty("真实姓名")
    private String realName;

    /** 手机号码 */
    @Excel(name = "手机号码", cellType = Excel.ColumnType.TEXT)
    @ApiModelProperty("手机号码")
    private String phonenumber;

    /** 身份证号 */
    @Excel(name = "身份证号", cellType = Excel.ColumnType.TEXT)
    @ApiModelProperty("身份证号")
    private String iDNumber;

    /** 受邀码 */
    @Excel(name = "受邀码", cellType = Excel.ColumnType.TEXT)
    @ApiModelProperty("受邀码")
    private String invitationCode;


    /** 用户邮箱 */
    @Excel(name = "用户邮箱")
    @ApiModelProperty("用户邮箱")
    private String email;

    /** 用户性别 */
    @Excel(name = "用户性别", readConverterExp = "0=男,1=女,2=未知")
    @ApiModelProperty("用户性别")
    private String sex;

    /** 用户头像 */
    @ApiModelProperty("用户头像")
    private String avatar;


}

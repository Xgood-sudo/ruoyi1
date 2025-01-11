package com.ruoyi.xnlmp.domain.vo;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.annotation.Excel.Type;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.xnlmp.domain.MpMembershipLevel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * 用户对象 sys_user
 *
 * @author ruoyi
 */
@ToString
@ApiModel(value = "专家标签对象")
public class SysUserVO extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @Excel(name = "用户序号", type = Type.EXPORT, cellType = ColumnType.NUMERIC, prompt = "用户编号")
    private Long userId;

    /**
     * 登录名称
     */
    @ApiModelProperty("登录名称")
    private String loginName;

    /**
     * 用户名称
     */
    @ApiModelProperty("用户名称")
    private String userName;

    @ApiModelProperty("真实姓名")
    private String realName;

    /**
     * 手机号码
     */
    @ApiModelProperty("手机号码")
    private String phonenumber;

    /**
     * 身份证号
     */
    @ApiModelProperty("身份证号")
    private String iDNumber;


    @ApiModelProperty("账号余额")
    private BigDecimal accountBalance;

    /**
     * 会员等级
     */
    @ApiModelProperty("会员等级")
    private String membershipLevelId;

    /**
     * 推荐码
     */
    @Excel(name = "推荐码", cellType = ColumnType.TEXT)
    @ApiModelProperty("推荐码")
    private String referralCode;

    /**
     * 受邀码
     */
    @Excel(name = "受邀码", cellType = ColumnType.TEXT)
    @ApiModelProperty("受邀码")
    private String invitationCode;

    /**
     * 省
     */
    @Excel(name = "省", cellType = ColumnType.TEXT)
    @ApiModelProperty("省")
    private String province;

    /**
     * 市
     */
    @Excel(name = "市", cellType = ColumnType.TEXT)
    @ApiModelProperty("市")
    private String city;

    /**
     * 县
     */
    @Excel(name = "县", cellType = ColumnType.TEXT)
    @ApiModelProperty("县")
    private String county;


    /**
     * 用户邮箱
     */
    @Excel(name = "用户邮箱")
    @ApiModelProperty("用户邮箱")
    private String email;

    /**
     * 用户性别
     */
    @Excel(name = "用户性别", readConverterExp = "0=男,1=女,2=未知")
    @ApiModelProperty("用户性别")
    private String sex;

    /**
     * 用户头像
     */
    private String avatar;


    @ApiModelProperty("会员等级")
    private MpMembershipLevel mpMembershipLevel;


    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getLoginName() {
        return loginName;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public String getiDNumber() {
        return iDNumber;
    }

    public void setiDNumber(String iDNumber) {
        this.iDNumber = iDNumber;
    }

    public String getMembershipLevelId() {
        return membershipLevelId;
    }

    public void setMembershipLevelId(String membershipLevelId) {
        this.membershipLevelId = membershipLevelId;
    }

    public String getReferralCode() {
        return referralCode;
    }

    public void setReferralCode(String referralCode) {
        this.referralCode = referralCode;
    }

    public String getInvitationCode() {
        return invitationCode;
    }

    public void setInvitationCode(String invitationCode) {
        this.invitationCode = invitationCode;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public MpMembershipLevel getMpMembershipLevel() {
        return mpMembershipLevel;
    }

    public void setMpMembershipLevel(MpMembershipLevel mpMembershipLevel) {
        this.mpMembershipLevel = mpMembershipLevel;
    }

    public BigDecimal getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(BigDecimal accountBalance) {
        this.accountBalance = accountBalance;
    }
}

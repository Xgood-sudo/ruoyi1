package com.neuhis.his.domain.entity.winlis;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.对象 las_rol_person
 * 
 * @author ruoyi
 * @date 2025-03-06
 */
@Setter
@Getter
@ToString
public class LasRolPerson extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 人员ID */
    private String personid;

    /** 人员姓名 */
    @Excel(name = "人员姓名")
    private String personname;

    /** 帐户名称 */
    @Excel(name = "帐户名称")
    private String loginname;

    /** 帐户密码 */
    @Excel(name = "帐户密码")
    private String loginpass;

    /** 检验者密码 */
    @Excel(name = "检验者密码")
    private String testerpass;

    /** 小组编码(生化组...) */
    @Excel(name = "小组编码(生化组...)")
    private String groupid;

    /** 角色标识(超级,主任,组长等),可设置多角色 */
    @Excel(name = "角色标识(超级,主任,组长等),可设置多角色")
    private String roleid;

    /** 可登录小组(01,02,03,)等 */
    @Excel(name = "可登录小组(01,02,03,)等")
    private String logingroup;

    /** 手写签名 */
    @Excel(name = "手写签名")
    private String manuscript;

    /** (1)来自HIS等外部系统;(0)自行维护人员 */
    @Excel(name = "(1)来自HIS等外部系统;(0)自行维护人员")
    private String issourcehis;

    /** 使用CA:1是0否 */
    @Excel(name = "使用CA:1是0否")
    private String isopenca;

    /** 有效:1是0否 */
    @Excel(name = "有效:1是0否")
    private String isenabled;

    /** 账号起始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "账号起始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date begindate;

    /** 账号终结时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "账号终结时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date enddate;

    /** 特批申请上限 */
    @Excel(name = "特批申请上限")
    private Long applylimit;

    /** 人员类别（检验员、医生、护士） */
    @Excel(name = "人员类别", readConverterExp = "检=验员、医生、护士")
    private String persontype;

    /** CA唯一码 */
    @Excel(name = "CA唯一码")
    private String cacardid;

    /** 是否已经读取更新列表 */
    @Excel(name = "是否已经读取更新列表")
    private String isreadedftpcon;

    /** 密码输入错误次数 */
    @Excel(name = "密码输入错误次数")
    private String pswerrcount;

    /** 是否锁定（0：未锁定；1：锁定） */
    @Excel(name = "是否锁定", readConverterExp = "0=：未锁定；1：锁定")
    private String islock;

    /** 审核者（账户）登出时间 */
    @Excel(name = "审核者", readConverterExp = "账=户")
    private Long loginboardtime;

    /** 检验者登出时间 */
    @Excel(name = "检验者登出时间")
    private Long testerboardtime;

    /** 可登录小组和角色(小组编码1@角色编码1,角色编码2...;小组编码2@角色编码1...) */
    @Excel(name = "可登录小组和角色(小组编码1@角色编码1,角色编码2...;小组编码2@角色编码1...)")
    private String logingrouprole;

    /** 外语手写签名 */
    @Excel(name = "外语手写签名")
    private String enmanuscript;

    /** 外语姓名 */
    @Excel(name = "外语姓名")
    private String enpersonname;
}

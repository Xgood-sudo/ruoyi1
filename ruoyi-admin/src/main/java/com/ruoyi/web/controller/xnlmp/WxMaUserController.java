package com.ruoyi.web.controller.xnlmp;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.bean.WxMaJscode2SessionResult;
import cn.binarywang.wx.miniapp.bean.WxMaPhoneNumberInfo;
import cn.binarywang.wx.miniapp.bean.WxMaUserInfo;
import cn.binarywang.wx.miniapp.util.WxMaConfigHolder;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.CacheUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.framework.shiro.service.SysPasswordService;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.xnlmp.config.WxMaProperties;
import com.ruoyi.xnlmp.utils.JsonUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.common.util.RandomUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

import static com.ruoyi.common.core.domain.AjaxResult.error;
import static com.ruoyi.common.core.domain.AjaxResult.success;

/**
 * 微信小程序用户接口
 */
@Api(tags = "微信小程序")
@RestController
@AllArgsConstructor
@Slf4j
@RequestMapping("/wx/user")
public class WxMaUserController {
    private final WxMaService wxMaService;
    @Autowired
    private SysPasswordService passwordService;
    @Autowired
    private final WxMaProperties wxMaProperties;
    @Autowired
    private ISysUserService userService;


    /**
     * 登陆接口
     */
    @ApiOperation(value = "登录")
    @GetMapping("/login/{code}")
    public AjaxResult login(@PathVariable String code) {
        if (StringUtils.isBlank(code)) {
            return error("empty jscode");
        }
        String appid = wxMaProperties.getConfigs().get(0).getAppid();
        if (!wxMaService.switchover(appid)) {
            throw new IllegalArgumentException(String.format("未找到对应appid=[%s]的配置，请核实！", appid));
        }

        try {
            WxMaJscode2SessionResult session = wxMaService.getUserService().getSessionInfo(code);
            log.info(session.getOpenid());
            //TODO 可以增加自己的逻辑，关联业务相关数据
            SysUser sysUser = userService.selectUserByOpenId(session.getOpenid());
            if (Objects.isNull(sysUser)) {
                //TODO 第一次访问
                sysUser = new SysUser();
                sysUser.setMpOpenId(session.getOpenid());
                sysUser.setLoginName(UUID.fastUUID().toString().substring(0,20));
                sysUser.setUserType(UserConstants.REGISTER_USER_TYPE);
                sysUser.setSalt(ShiroUtils.randomSalt());
                sysUser.setPassword(passwordService.encryptPassword(sysUser.getLoginName(), UserConstants.DEFAULT_PASSWORD, sysUser.getSalt()));
                sysUser.setPwdUpdateDate(DateUtils.getNowDate());
                sysUser.setRoleIds(new Long[]{101L});
                userService.insertUser(sysUser);
            }
            UsernamePasswordToken token = new UsernamePasswordToken(sysUser.getLoginName(), UserConstants.DEFAULT_PASSWORD, false);
            Subject subject = SecurityUtils.getSubject();
            try {
                subject.login(token);
                String sessionId = (String) subject.getSession().getId();
                CacheUtils.put(sessionId, session.getSessionKey());
                sysUser.setToken(sessionId);
                sysUser.setReferralCode((((Math.random()*9+1)*100000)) + "");
                sysUser.setMpOpenId("*******************");
                return success(sysUser);
            } catch (AuthenticationException e) {
                String msg = "用户或密码错误";
                if (com.ruoyi.common.utils.StringUtils.isNotEmpty(e.getMessage())) {
                    msg = e.getMessage();
                }
                return error(msg);
            }
        } catch (WxErrorException e) {
            log.error(e.getMessage(), e);
            return error(e.toString());
        } finally {
            WxMaConfigHolder.remove();//清理ThreadLocal
        }
    }

    /**
     * <pre>
     * 获取用户信息接口
     * </pre>
     */
    @ApiOperation(value = "获取用户信息")
    @GetMapping("/info")
    public AjaxResult info(String signature, String rawData, String encryptedData, String iv) {
        String appId = wxMaProperties.getConfigs().get(0).getAppid();
        if (!wxMaService.switchover(appId)) {
            throw new IllegalArgumentException(String.format("未找到对应appid=[%s]的配置，请核实！", appId));
        }
        // 获取当前登录用户
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        Object object = CacheUtils.get(subject.getSession().getId().toString());
        String sessionKey = object.toString();
        // 用户信息校验
        if (!wxMaService.getUserService().checkUserInfo(sessionKey, rawData, signature)) {
            WxMaConfigHolder.remove();//清理ThreadLocal
            return error("校验必败");
        }

        // 解密用户信息
        WxMaUserInfo userInfo = wxMaService.getUserService().getUserInfo(sessionKey, encryptedData, iv);
        principal.setAvatar(userInfo.getAvatarUrl());
        principal.setUserName(userInfo.getNickName());
        userService.updateUserInfo(principal);
        WxMaConfigHolder.remove();//清理ThreadLocal
        return success(principal);
    }

    /**
     * <pre>
     * 获取用户绑定手机号信息
     * </pre>
     */
    @ApiOperation(value = "获取用户手机号")
    @GetMapping("/phone")
    public AjaxResult phone(String signature,
                        String rawData, String encryptedData, String iv) {
        String appid = wxMaProperties.getConfigs().get(0).getAppid();
        if (!wxMaService.switchover(appid)) {
            throw new IllegalArgumentException(String.format("未找到对应appid=[%s]的配置，请核实！", appid));
        }
        // 获取当前登录用户
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        Object object = CacheUtils.get(subject.getSession().getId().toString());
        String sessionKey = object.toString();
        // 用户信息校验
        if (!wxMaService.getUserService().checkUserInfo(sessionKey, rawData, signature)) {
            WxMaConfigHolder.remove();//清理ThreadLocal
            return error("校验必败");
        }

        // 解密
        WxMaPhoneNumberInfo phoneNoInfo = wxMaService.getUserService().getPhoneNoInfo(sessionKey, encryptedData, iv);
        log.info("获取到的手机号信息：{}", JsonUtils.toJson(phoneNoInfo));
        String phoneNumber = phoneNoInfo.getPhoneNumber();
        principal.setPhonenumber(phoneNumber);
        principal.setLoginName(phoneNumber);
        //更新手机号
        userService.updateUserInfo(principal);
        WxMaConfigHolder.remove();//清理ThreadLocal
        return success(principal);
    }


    @ApiOperation(value = "获取用户手机号")
    @GetMapping("/phoneNumber")
    public AjaxResult phoneNumber(String encryptedData, String iv) {
        String appid = wxMaProperties.getConfigs().get(0).getAppid();
        if (!wxMaService.switchover(appid)) {
            throw new IllegalArgumentException(String.format("未找到对应appid=[%s]的配置，请核实！", appid));
        }
        // 获取当前登录用户
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        Object object = CacheUtils.get(subject.getSession().getId().toString());
        String sessionKey = object.toString();
        // 解密
        WxMaPhoneNumberInfo phoneNoInfo = wxMaService.getUserService().getPhoneNoInfo(sessionKey, encryptedData, iv);
        log.info("获取到的手机号信息：{}", JsonUtils.toJson(phoneNoInfo));
        String phoneNumber = phoneNoInfo.getPhoneNumber();
        principal.setPhonenumber(phoneNumber);
        principal.setLoginName(phoneNumber);
        principal.setSalt(ShiroUtils.randomSalt());
        principal.setPassword(passwordService.encryptPassword(principal.getLoginName(), UserConstants.DEFAULT_PASSWORD, principal.getSalt()));
        //更新手机号
        userService.updateUserInfo(principal);
        WxMaConfigHolder.remove();//清理ThreadLocal
        return success(principal);
    }

}

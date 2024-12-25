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
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.xnlmp.config.WxMaProperties;
import com.ruoyi.xnlmp.utils.JsonUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import org.apache.commons.collections.ListUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.aspectj.weaver.ast.Var;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static com.ruoyi.common.core.domain.AjaxResult.error;
import static com.ruoyi.common.core.domain.AjaxResult.success;

/**
 * 微信小程序用户接口
 */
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
    @GetMapping("/login/{code}")
    public AjaxResult login(@PathVariable  String code) {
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
            if (Objects.isNull(sysUser)){
                //TODO 第一次访问
                sysUser = new SysUser();
                sysUser.setMpOpenId(session.getOpenid());
                sysUser.setLoginName(UUID.fastUUID().toString());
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
                String str = UUID.fastUUID().toString();
                subject.login(token);
                String sessionId = (String) subject.getSession().getId();
                CacheUtils.put(sessionId, session.getSessionKey());
                CacheUtils.put(sessionId, subject);
                sysUser.setToken(sessionId);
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
    @GetMapping("/info")
    public String info(String signature, String rawData, String encryptedData, String iv) {
        String appId = wxMaProperties.getConfigs().get(0).getAppid();
        if (!wxMaService.switchover(appId)) {
            throw new IllegalArgumentException(String.format("未找到对应appid=[%s]的配置，请核实！", appId));
        }
        //TODO 获取当前登录用户
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        Object object = CacheUtils.get(principal.getMpOpenId());
        String sessionKey = object.toString();
        // 用户信息校验
        if (!wxMaService.getUserService().checkUserInfo(sessionKey, rawData, signature)) {
            WxMaConfigHolder.remove();//清理ThreadLocal
            return "user check failed";
        }

        // 解密用户信息
        WxMaUserInfo userInfo = wxMaService.getUserService().getUserInfo(sessionKey, encryptedData, iv);
        principal.setAvatar(userInfo.getAvatarUrl());
        principal.setUserName(userInfo.getNickName());
        userService.updateUserInfo(principal);
        WxMaConfigHolder.remove();//清理ThreadLocal
        return JsonUtils.toJson(userInfo);
    }

    /**
     * <pre>
     * 获取用户绑定手机号信息
     * </pre>
     */
    @GetMapping("/phone")
    public String phone(String signature,
                        String rawData, String encryptedData, String iv) {
        String appid = wxMaProperties.getConfigs().get(0).getAppid();
        if (!wxMaService.switchover(appid)) {
            throw new IllegalArgumentException(String.format("未找到对应appid=[%s]的配置，请核实！", appid));
        }
        //TODO 获取当前登录用户
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        Object object = CacheUtils.get(principal.getMpOpenId());
        String sessionKey = object.toString();
        // 用户信息校验
        if (!wxMaService.getUserService().checkUserInfo(sessionKey, rawData, signature)) {
            WxMaConfigHolder.remove();//清理ThreadLocal
            return "user check failed";
        }

        // 解密
        WxMaPhoneNumberInfo phoneNoInfo = wxMaService.getUserService().getPhoneNoInfo(sessionKey, encryptedData, iv);
        String phoneNumber = phoneNoInfo.getPhoneNumber();
        principal.setPhonenumber(phoneNumber);
        principal.setLoginName(phoneNumber);
        //更新手机号
        userService.updateUserInfo(principal);
        WxMaConfigHolder.remove();//清理ThreadLocal
        return JsonUtils.toJson(phoneNoInfo);
    }

}

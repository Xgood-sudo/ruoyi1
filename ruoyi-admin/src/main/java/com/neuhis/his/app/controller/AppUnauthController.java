package com.neuhis.his.app.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONUtil;
import com.neuhis.quartz.task.common.JobService;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.IpUtils;
import com.neuhis.utils.JWTUtil;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.service.*;
import com.ruoyi.framework.shiro.service.SysPasswordService;
import com.ruoyi.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;

/**
 * 存储过程Controller
 *
 * @author zhangbin
 * @date 2023-08-23
 */
@Api(value = "/open", tags = "免授权统一接口")
@RestController
@RequestMapping("/open/common")
@Slf4j
public class AppUnauthController extends BaseController {

    @Autowired
    ISysUserService sysUserService;
    @Autowired
    private SysPasswordService passwordService;
    @Resource
    private IBjCaService bjCaService;

    @Autowired
    IComDictionaryService comDictionaryService;

    @GetMapping("/bjca/startAutoSign")
    public AjaxResult bjcaAuto() {
        bjCaService.startAutoSign();
        return AjaxResult.success("成功");
    }

    @GetMapping("/getIp")
    public AjaxResult getIp() {
        String hostIp = IpUtils.getHostIp();
        return AjaxResult.success(hostIp);
    }

    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "获取token",
            notes = "1、获取授权token，在请求其他需要鉴权的接口时，需要将token携带在请求头中，格式：authorization:Bearer token值<br/>" +
                    "2、token有效期为24小时，请及时刷新token<br/>" +
                    "3、也可根据调用接口返回值信息判断token过期时进行刷新，过期消息返回格式：{\"code\"：500，\"msg\"：\"token失效\"},{\"code\"：500，\"msg\"：\"token错误\"}",
            httpMethod = "POST",
            produces = "application/json")
    @PostMapping("/getAccessToken")
    public AjaxResult getToken(String userName, String pwd) throws UnsupportedEncodingException {
        if (StringUtils.isBlank(userName) || StringUtils.isBlank(pwd)) {
            return AjaxResult.warn("用户名密码不能为空");
        }
        SysUser sysUser = sysUserService.selectUserByLoginName(userName);
        if (sysUser != null) {
            String password = passwordService.encryptPassword(sysUser.getLoginName(), pwd, sysUser.getSalt());
            if (!password.equals(sysUser.getPassword())) {
                return AjaxResult.warn("用户名或密码错误");
            }
            String access_token = JWTUtil.createToken(sysUser.getUserId());
            return AjaxResult.success("成功", access_token);
        }
        return AjaxResult.warn("失败");
    }

    @Autowired
    JobService jobService;
    @Autowired
    IBizProcedureService bizProcedureService;
    @Autowired
    IPhaComBaseinfoService phaComBaseinfoService;

    @ApiOperation(value = "测试",
            notes = "",
            httpMethod = "POST",
            produces = "application/json")
    @GetMapping("/test")
    public AjaxResult runScript() {
        log.info("测试开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
        List<Map<String, String>> list = phaComBaseinfoService.selectDrugListCache();
        FileUtil.writeString(JSONUtil.toJsonStr(AjaxResult.success(list)),FileUtil.newFile("E:\\test\\test.json"),"utf-8");
        log.info("测试结束" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
        return AjaxResult.success("end");
    }
}

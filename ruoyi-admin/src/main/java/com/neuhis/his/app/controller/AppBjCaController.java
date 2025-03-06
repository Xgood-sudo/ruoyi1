package com.neuhis.his.app.controller;

import cn.hutool.core.codec.Base64;
import com.neuhis.his.domain.vo.bjca.BjCaResult;
import com.neuhis.his.domain.vo.bjca.CaStartVo;
import com.neuhis.his.service.IBjCaService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 描述信息
 *
 * @author dazer
 * @date 2025/3/4 15:14
 **/
@Api(value = "/open/bjca", tags = "北京CA")
@RestController
@RequestMapping("/open/bjca")
@Slf4j
public class AppBjCaController {
    @Resource
    private IBjCaService bjCaService;
    /**
     * startAutoSign启动自动签名获取的签名数据，[签名任务id]
     */
    private String autoSignSignDataId = "SD_4c6ec5f6-22e3-4fae-b2aa-681e5beacf1e";

    @GetMapping("/startAutoSign")
    @ApiOperation(value = "步骤A：启动自动签名", notes = "步骤1、启动自动签名，获取签名二维码，让医师使用【协同签名】进行签名")
    public AjaxResult bjcaAuto() {
        autoSignSignDataId = bjCaService.startAutoSign();
        return AjaxResult.success(autoSignSignDataId);
    }

    @GetMapping("/autoSign")
    @ApiOperation(value = "步骤B：对原始数据进行签名获取签名证书", notes = "步骤2、对原始数据进行签名获取签名证书、密文")
    public AjaxResult autoSign() {
        BjCaResult<CaStartVo>  caStartVo =  bjCaService.autoSign(autoSignSignDataId, Base64.encode("aaaaa"));
        return AjaxResult.success(caStartVo);
    }

    @GetMapping("/createAndGetTssInfo")
    @ApiOperation(value = "步骤C：产生时间戳", notes = "步骤3、产生时间戳")
    public AjaxResult createAndGetTssInfo() {
        String caStartVo =  bjCaService.createAndGetTssInfo( Base64.encode("aaaaa"));
        return AjaxResult.success(caStartVo);
    }
}

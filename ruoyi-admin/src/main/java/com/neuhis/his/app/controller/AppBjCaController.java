package com.neuhis.his.app.controller;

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

    @GetMapping("/startAutoSign")
    @ApiOperation(value = "启动自动签名", notes = "启动自动签名")
    public AjaxResult bjcaAuto() {
        return AjaxResult.success(bjCaService.startAutoSign());
    }
}

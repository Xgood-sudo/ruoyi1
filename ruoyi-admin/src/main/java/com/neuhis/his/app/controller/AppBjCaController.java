package com.neuhis.his.app.controller;

import cn.hutool.core.codec.Base64;
import com.neuhis.his.domain.vo.bjca.BjCaResult;
import com.neuhis.his.domain.vo.bjca.CaResultVo;
import com.neuhis.his.domain.vo.bjca.CaStartVo;
import com.neuhis.his.service.IBjCaService;
import com.neuhis.his.service.winlis.ILasSapSampleregService;
import com.neuhis.his.service.winlis.IWinLisService;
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
    @Resource
    private IWinLisService winLisService;
    @Resource
    private ILasSapSampleregService lasSapSampleregService;
    /**
     * startAutoSign启动自动签名获取的签名数据，[签名任务id]
     * 使用过的任务id: SD_4c6ec5f6-22e3-4fae-b2aa-681e5beacf1e
     * 使用过的任务id: SD_892d8817-4a96-445c-a5c1-2eb9f334fecc
     */
    private String autoSignSignDataId = "SD_4c6ec5f6-22e3-4fae-b2aa-681e5beacf1e";

    @GetMapping("/startAutoSign")
    @ApiOperation(value = "步骤A：启动自动签名", notes = "步骤1、启动自动签名，获取签名二维码，让医师使用【协同签名】进行签名")
    public AjaxResult bjcaAuto() {
        //89003046 自动签未开启或已过期, 如果；提示这个，需要重新【协同签名】app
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
    public AjaxResult createAndGetTssInfo(String signature) {
        String caStartVo =  bjCaService.createAndGetTssInfo( Base64.encode("aaaaa"), signature);
        return AjaxResult.success(caStartVo);
    }

    @GetMapping("/getWinLisCaInfo")
    @ApiOperation(value = "获取：Winlis的CA原文", notes = "获取：Winlis的CA原文;生成CA信息（签名结果、证书、时间戳）")
    public AjaxResult getWinLisCaInfo() {
        //String caOriginText =  winLisService.getWinLisCaOriginText("20250228", "WSW_caris200", "9999");
        //CaResultVo caResultVo =  winLisService.generateBjCaInfo("20250228", "WSW_caris200", "9999", autoSignSignDataId);
        //return AjaxResult.success(caResultVo);
        //return AjaxResult.success(lasSapSampleregService.selectWaitingCaSignList("202503", 10));
        return AjaxResult.success(winLisService.winlistCaTask("202503", 10));
    }
}

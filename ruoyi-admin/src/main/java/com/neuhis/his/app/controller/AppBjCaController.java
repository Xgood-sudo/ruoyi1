package com.neuhis.his.app.controller;

import cn.hutool.core.codec.Base64;
import com.neuhis.his.domain.vo.bjca.BjCaResult;
import com.neuhis.his.domain.vo.bjca.CaResultVo;
import com.neuhis.his.domain.vo.bjca.CaStartVo;
import com.neuhis.his.service.IBjCaService;
import com.neuhis.his.service.his.IEmrCaService;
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
    private IEmrCaService emrCaService;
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

    @GetMapping("/getEmrCaTimeStamp")
    @ApiOperation(value = "获取：Emr的CA签名", notes = "获取：Emr的CA签名（签名结果、证书、时间戳）")
    public AjaxResult getEmrCaTimeStamp() {
        String oriDataBase64 = "1/C+tLXEu7zV37ywvNLK9Lvyt6i2qLzgu6TIy6GiytrIqM6vzdDIy6O6DQogICAgICDE+rrDIcrXz8i40NC7xPoow8cp0aHU8dTaztLUur7N1e+ho7C01dXPzNH0ytChos73sLLK0NK9saPV/rLftci55raoo6jS7LXYss7V1c/M0fTK0NK9saPWp7i2t7bOp9a00NCjqaOsuPm+3cT6tcSyocfp0OjSqqOs1NrXodS61e/BxtbQyea8sLzssumhotPD0qmhorrEssShotbOwca8sMbky/uzrNK9saPWp7i2t7bOp7XE0r3Bxrf+zvHP7sS/o6zQ6M/yxPq78sT6tcS80sr0o6i84LukyMuhosrayKjOr83QyMujqcu1w/fH6b/2o6zV97XDzazS4sjPv8nHqdfWuvOjrLe9v8nWtNDQoaMNCsjnufvE+sHLveLJz8r2uObWqsTayN26zbe2zqfN4tbOwcbP7sS/o6zH68T6x6nK8NLivPuhow0KyNUgIMbaDQrP7iAgxL8NCsr9wb8NCr3wICC27g0K0r3Kprvyu6TKv8epw/sNCru81d+78rzSyvShosrayKjOr83QyMvNrNLix6nD+w0K0+u7vNXfudjPtQ0KMjAyNS0wMy0wMyAxMTo1MA0KtLLOu7fRDQrOxLG+v/IyDQqzrDMy1Kqyv7fWDQoNCru81d/HqcP7DQq4uMWuDQoyMDI1LTAzLTAzIDExOjUxDQrG+NG5scMNCs7Esb6/8jUNCjIw1Kovsr/Ouw0KLw0Ku7zV38epw/sNCri4xa4NCjIwMjUtMDMtMDMgMTE6NTENCrnI69e4yuvEoaK24M+pwdfWrPWjtai87g0KzsSxvr/yOA0K19S30Q0KLw0Ku7zV38epw/sNCri4xa4NCsjVxtoNCs7Esb6/8jEwDQrOxLG+v/IxMQ0KzsSxvr/yMTINCsepw/sNCru81d/HqcP7DQoNCsjVxtoNCs7Esb6/8jEzDQrOxLG+v/IxNA0KzsSxvr/yMTUNCsepw/sNCru81d/HqcP7DQoNCsjVxtoNCs7Esb6/8jE2DQrOxLG+v/IxNw0KzsSxvr/yMTgNCsepw/sNCru81d/HqcP7DQoNCsjVxtoNCs7Esb6/8jE5DQrOxLG+v/IyMA0KzsSxvr/yMjINCsepw/sNCru81d/HqcP7DQoNCsjVxtoNCs7Esb6/8jIzDQrOxLG+v/IyNA0KzsSxvr/yMjUNCsepw/sNCru81d/HqcP7DQoNCsjVxtoNCs7Esb6/8jI2DQrOxLG+v/IyNw0KzsSxvr/yMjgNCsepw/sNCru81d/HqcP7DQoNCrG4ICAgINeiDQoNCg0KDQoNCg0KDQrXoqO619S30c/uxL+w/MCos6yz9rv5sb7SvbGj1qe4tre2zqe1xNXvwcbP7sS/oaLSqca3oaK6xLLEo6iyu7D8uqy49sjLz8jQ0NfUuLbP7sS/o6mjrLOs1qe4trHq17y1xLSyzru30bXIoaM=";
        String signature = "MEYCIQDvWclEztEGqpnd8J1zSxAnYMAwskI1P5Aznb5auDd2JwIhAJFD+EQ4CDDmMyG1GMnXnNC72+yEoWDjWMysGYypQVj6";
        return AjaxResult.success(emrCaService.generateBjCaTimestamp(oriDataBase64, signature));
    }

}

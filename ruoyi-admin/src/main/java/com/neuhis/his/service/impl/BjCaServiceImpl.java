package com.neuhis.his.service.impl;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.neuhis.his.common.config.BjCaConfig;
import com.neuhis.his.domain.vo.bjca.BjCaResult;
import com.neuhis.his.domain.vo.bjca.CaCreateAndGetTssInfoVo;
import com.neuhis.his.domain.vo.bjca.CaStartAutoSignVo;
import com.neuhis.his.domain.vo.bjca.CaStartVo;
import com.neuhis.his.service.IBjCaService;
import com.neuhis.utils.BjcaUtil;
import com.ruoyi.common.utils.StringUtils;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 北京CA自动签名，用于补历史签名数据
 *
 * @author dazer
 * @date 2025/3/3 19:27
 **/
@Getter
@Setter
@Slf4j
@Service
public class BjCaServiceImpl implements IBjCaService {
    @Autowired
    private BjCaConfig bjCaConfig;
    /**
     * 通过 https://demo-system.isignet.cn/signHelper/sign.html 校验签名值是否正确
     * @return
     */
    @Override
    public String startAutoSign() {
        Map<String, String> params = getBjCaCommonParams();
        params.put("userId", bjCaConfig.getUserId());//用户 Id，医生的CA系统协同用户iD
        params.put("timeRegion", "86400");//自动签名的过期时间，单位为秒（默认最长 86400秒，即 24 小时，也可以通过管理端系统重新设置）
        //requireQrCode: 不能穿传参数，否则提示：{"status":89000005,"message":"验证请求签名错误"}
        BjCaResult<CaStartAutoSignVo> result = postBjCa(bjCaConfig.getServerStartAuthSign(), params, CaStartAutoSignVo.class);
        if (result.isSuccess() && result.getData() != null) {
            if (StringUtils.isNotEmpty(result.getData().getQrCode())) {
                CaStartAutoSignVo.QrCodeVo qrCodeVo = JSON.parseObject(result.getData().getQrCode(), CaStartAutoSignVo.QrCodeVo.class);
                log.info("签署的任务id二维码JSON字符串：" + JSON.toJSONString(qrCodeVo));
                result.getData().setQrCodeVo(qrCodeVo);
            }
            return result.getData().getSignDataId();
        }
        return "";
    }

    @Override
    public BjCaResult<CaStartVo> autoSign(String autoSignSignDataId, String oriDataBase64) {
        //region 参数校验
        if (StrUtil.isNotEmpty(oriDataBase64) && !Base64.isBase64(oriDataBase64)) {
            throw new IllegalArgumentException("原文必须是base64编码");
        }
        //endregion

        Map<String, String> params = getBjCaCommonParams();
        params.put("userId", bjCaConfig.getUserId());//用户 Id，用户 Id，医生的CA系统协同用户iD
        params.put("title", "lis签名");//标题（最长不超过100个字符），非必填
        params.put("dataType", "DATA");//原文类型（DATA：原文，HASH：hash 数据，WEB_SEAL： 网页签章）
        params.put("algo", "SM3withSM2");//签名算法(SM3withSM2)
        params.put("description", "lis签名描述");//描述（最长不超过200个字符）
        params.put("data", oriDataBase64);//待签数据（必须是 base64编码）
        params.put("signToken", autoSignSignDataId);//开启自动签返回的 signDataId
        return postBjCa(bjCaConfig.getServerAuthSign(), params, CaStartVo.class);
    }

    @Override
    public String createAndGetTssInfo(String oriDataBase64, String signature) {
        //region 参数校验
        if (StrUtil.isNotEmpty(oriDataBase64) && !Base64.isBase64(oriDataBase64)) {
            throw new IllegalArgumentException("原文必须是base64编码");
        }
        //endregion
        Map<String, String> params = getBjCaCommonParams();
        params.put("oriData", oriDataBase64);//数据原文oriData: 数据原文和自动签名接口里面传的数据原文保持一致就行， 待签数据（必须是 base64编码）
        params.put("attachCert", StrUtil.isNotEmpty(signature) ? "true" : "false");//最终产生的时间戳是否带证书 (true/false)
        params.put("signature", signature);//最终产生的时间戳是否带证书 (true/false)
        BjCaResult<CaCreateAndGetTssInfoVo> result = postBjCa(bjCaConfig.getServerTssInfo(), params, CaCreateAndGetTssInfoVo.class);
        return result.isSuccess() ? result.getData().getTsResp() : "";
    }

    @SuppressWarnings("all")
    private <T> BjCaResult<T> postBjCa(String url, Map<String, String> params,  Class<T> clazz) {
        String requestJson = "";
        String resultJson = "";
        BjCaResult<T> bjCaResult = new BjCaResult<>();
        try {
            requestJson =  BjcaUtil.RequestUtils.generateRequestJson(params, bjCaConfig.getAppSecret());
            resultJson = BjcaUtil.HTTPUtils.post(bjCaConfig.getServerBase() + url, requestJson);
            bjCaResult = JSON.parseObject(resultJson, BjCaResult.class);
            if (bjCaResult.isSuccess()) {
                bjCaResult.setData(JSON.parseObject(JSON.toJSONString(bjCaResult.getData()), clazz));
            }
        } catch (Exception e) {
           resultJson = "请求CA报错：" + e.getMessage();
        }
        log.info("\n" +
                "北京CA开始HTTP请求，URL：" + (bjCaConfig.getServerBase()+url) + "\n," +
                "请求入参：" + requestJson + "\n" +
                "响应结果：" + resultJson);
        //89003046 自动签未开启或已过期, 如果；提示这个，需要重新【协同签名】app，后续所有的操作都无法进行
        if (bjCaResult.getStatus() != null && bjCaResult.getStatus().equals(89003046L)) {
            throw new RuntimeException("错误码：89003046；错误信息：自动签未开启或已过期，请重新【协同签名】app，后续所有的操作都无法进行,所有操作需要中断！");
        }
        return bjCaResult;
    }

    private Map<String, String> getBjCaCommonParams() {
        Map<String, String> params = new HashMap<>();
        params.put("version", "1.0");
        params.put("appId", bjCaConfig.getAppId());
        params.put("signAlgo", "HMAC");//签名算法（默认传入 HMAC），使用的算法为 HMAC-SHA256
        return params;
    }
}

package com.neuhis.his.service.impl;

import com.alibaba.fastjson.JSON;
import com.neuhis.his.common.config.BjCaConfig;
import com.neuhis.his.domain.vo.bjca.BjCaResult;
import com.neuhis.his.domain.vo.bjca.CaStartAutoSignVo;
import com.neuhis.his.service.IBjCaService;
import com.neuhis.utils.BjcaUtil;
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
        params.put("timeRegion", " 86400");//自动签名的过期时间，单位为秒（默认最长 86400秒，即 24 小时，也可以通过管理端系统重新设置）
        params.put("requireQrCode", "Y");//是否返回二维码（只能传入 Y、N 两种类型,如果 传 Y，会将二维码图片 base64 编码后返回）
        BjCaResult<CaStartAutoSignVo> result = postBjCa(bjCaConfig.getServerStartAuthSign(), params);
        if (result.isSuccess()) {
            return result.getData().getSignDataId();
        }
        return "";
    }

    @Override
    public void autoSign(String signDataId, String oriDataBase64) {
        Map<String, String> params = getBjCaCommonParams();
        params.put("userId", bjCaConfig.getUserId());//用户 Id，用户 Id，医生的CA系统协同用户iD
        params.put("dataType", "DATA");//原文类型（DATA：原文，HASH：hash 数据WEB_SEAL：网页签章）
        params.put("algo", "SM3withSM2");//签名算法(SM3withSM2)
        params.put("data", oriDataBase64);//待签数据（必须是 base64编码）
        params.put("signToken", signDataId);//开启自动签返回的 signDataId
        params.put("title", "");//标题（最长不超过100个字符），非必填
        params.put("description", "");//描述（最长不超过200个字符），非必填
        postBjCa(bjCaConfig.getServerAuthSign(), params);
    }

    @Override
    public void createAndGetTssInfo(String oriDataBase64) {
        Map<String, String> params = getBjCaCommonParams();
        params.put("oriData", "");//数据原文oriData: 数据原文和自动签名接口里面传的数据原文保持一致就行， 待签数据（必须是 base64编码）
        params.put("attachCert", "false");//最终产生的时间戳是否带证书 (true/false)
        postBjCa(bjCaConfig.getServerTssInfo(), params);
    }

    private <T> BjCaResult<T> postBjCa(String url, Map<String, String> params) {
        String requestJson = "";
        String result = "";
        BjCaResult<T> bjCaResult = new BjCaResult<>();
        try {
            requestJson =  BjcaUtil.RequestUtils.generateRequestJson(params, bjCaConfig.getAppSecret());
            result = BjcaUtil.HTTPUtils.post(bjCaConfig.getServerBase() + bjCaConfig.getServerStartAuthSign(), requestJson);
            bjCaResult = JSON.parseObject(result, BjCaResult.class);
        } catch (Exception e) {
           result = "请求CA报错：" + e.getMessage();
        }
        log.info("北京CA开始HTTP请求，URL：" + url + "\n," +
                " 请求入参：" + requestJson + "\n" +
                "响应结果" + result);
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

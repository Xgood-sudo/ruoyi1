package com.neuhis.his.service;

import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.ruoyi.common.core.domain.AjaxResult;
import com.neuhis.his.domain.BizApi;
import com.neuhis.his.service.impl.LicenseServiceImpl;
import org.springframework.stereotype.Service;

@Service

public class WebApiService {

    public AjaxResult pushData(String url ,String JsonData, BizApi bizApi) {
        try {
            String post = HttpUtil.post(url+bizApi.getApiUrl(), JsonData);
            JSONObject jsonObject = JSONUtil.parseObj(post);
            String result = jsonObject.getStr("result");
            String desc = jsonObject.getStr("desc");
            if (result.toUpperCase().equals("TRUE")) {
                return AjaxResult.success("推送成功", desc);
            } else {

                return AjaxResult.error("推送失败", desc);
            }


        } catch (Exception e) {
            return AjaxResult.error("推送失败", e.getCause());
        }

    }
}

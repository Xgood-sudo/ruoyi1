package com.ruoyi.web.controller.xnlmp;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Api(tags = "基本信息")
@Controller
@RequestMapping("/xnlmp/basicInfo")
public class BasicInformationController extends BaseController {

    @Value("${xnlmp.basicInfo.tel}")
    public String tel;

    @Value("${xnlmp.basicInfo.payment}")
    public Boolean isPayment;

    @Value("${xnlmp.basicInfo.query}")
    public Boolean isQuery;

    @ApiOperation(value = "查询")
    @GetMapping()
    @ResponseBody
    public AjaxResult details() {
        Map<String, Object> map = new HashMap<>();
        map.put("tel",tel);
        map.put("isPayment",isPayment);
        map.put("isQuery",isQuery);
        return success(map);
    }
}

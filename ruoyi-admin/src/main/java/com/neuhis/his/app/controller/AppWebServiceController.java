package com.neuhis.his.app.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.neuhis.his.service.his.IComDictionaryService;
import com.neuhis.his.service.his.IComPatientinfoService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 存储过程Controller
 *
 * @author zhangbin
 * @date 2023-08-23
 */
@Api(value = "/app", tags = "app统一接口")
@RestController
@RequestMapping("/app/ws")
@Slf4j
public class AppWebServiceController extends BaseController {
    @Autowired
    IComPatientinfoService comPatientinfoService;

    @Autowired
    IComDictionaryService comDictionaryService;

}

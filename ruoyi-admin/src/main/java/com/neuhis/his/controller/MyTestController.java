package com.neuhis.his.controller;

import com.neuhis.his.domain.entity.LicenseEntity;
import com.neuhis.his.service.Db1DataService;
import com.neuhis.his.service.OracleSlaveDataService;
import com.neuhis.his.service.impl.LicenseServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.neuhis.his.domain.dto.Response;
import springfox.documentation.spring.web.json.Json;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import com.alibaba.fastjson.JSON;

@Api(value = "/api", tags = "免授权统一接口")
@RestController
@RequestMapping(value = "/api/test")
public class MyTestController  {
    @Resource
    Db1DataService db1DataService;
    @Resource
    OracleSlaveDataService oracleSlaveDataService;

    @GetMapping("test")
    public String test(){

        return "test1";
    }

    @GetMapping("test1")
    public List<Map<String,Object>> test1(){
        List<Map<String,Object>> data = db1DataService.execQuery("select * from neuhis.closeloop_nodeinfo");
        return data;
    }


    @GetMapping("test3")
    public List<Map<String,Object>> test3(){
        List<Map<String,Object>> data = oracleSlaveDataService.execQuery("select * from hit_app.closeloop_nodeinfo");
        return data;
    }
    @GetMapping("License")
    public static String LicenseCreate(LicenseEntity entity) throws Exception {
        return LicenseServiceImpl.encrypt(JSON.toJSONString(entity));
    }
}

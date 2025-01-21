package com.neuhis.his.app.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdcardUtil;
import cn.hutool.json.JSONUtil;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.common.ComDictionaryTypeEnum;
import com.neuhis.his.domain.entity.ComEmployee;
import com.neuhis.his.domain.entity.ComPatientinfo;
import com.neuhis.his.domain.vo.EmployeeVO;
import com.neuhis.his.domain.vo.FeeConfirmVO;
import com.neuhis.his.domain.vo.JZComPatientInfoVO;
import com.neuhis.his.service.IComDictionaryService;
import com.neuhis.his.service.IComEmployeeService;
import com.neuhis.his.service.IComPatientinfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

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

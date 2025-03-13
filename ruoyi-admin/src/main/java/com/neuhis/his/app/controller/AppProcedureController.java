package com.neuhis.his.app.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.neuhis.his.domain.entity.BizProcedure;
import com.neuhis.his.service.IBizProcedureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

/**
 * 存储过程Controller
 * 
 * @author zhangbin
 * @date 2023-08-23
 */
@Controller
@RequestMapping("/app/procedure")
public class AppProcedureController extends BaseController
{
    @Autowired
    private IBizProcedureService bizProcedureService;

    /**
     * 执行存储过程（页面）
     */
    @GetMapping("run/{id}")
    public String run(@PathVariable("id") Long id, ModelMap mmap)
    {
        BizProcedure bizProcedure = bizProcedureService.selectBizProcedureById(id);
        mmap.put("bizProcedure", bizProcedure);
        return "app/procedure" + "/run";
    }

    /**
     * 执行存储过程
     */
    @PostMapping("run")
    @ResponseBody
    public AjaxResult runSave(BizProcedure bizProcedureParam)
    {
        bizProcedureService.runProcedure(bizProcedureParam);
        return AjaxResult.success();
    }
}

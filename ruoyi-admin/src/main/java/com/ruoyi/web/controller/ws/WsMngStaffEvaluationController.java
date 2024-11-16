package com.ruoyi.web.controller.ws;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.WsMngStaffEvaluation;
import com.ruoyi.system.service.IWsMngStaffEvaluationService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 员工周期评估Controller
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
@Controller
@RequestMapping("/ws/evaluation")
public class WsMngStaffEvaluationController extends BaseController
{
    private String prefix = "ws/evaluation";

    @Autowired
    private IWsMngStaffEvaluationService wsMngStaffEvaluationService;

    @RequiresPermissions("ws:evaluation:view")
    @GetMapping()
    public String evaluation()
    {
        return prefix + "/evaluation";
    }

    /**
     * 查询员工周期评估列表
     */
    @RequiresPermissions("ws:evaluation:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        startPage();
        List<WsMngStaffEvaluation> list = wsMngStaffEvaluationService.selectWsMngStaffEvaluationList(wsMngStaffEvaluation);
        return getDataTable(list);
    }

    /**
     * 导出员工周期评估列表
     */
    @RequiresPermissions("ws:evaluation:export")
    @Log(title = "员工周期评估", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        List<WsMngStaffEvaluation> list = wsMngStaffEvaluationService.selectWsMngStaffEvaluationList(wsMngStaffEvaluation);
        ExcelUtil<WsMngStaffEvaluation> util = new ExcelUtil<WsMngStaffEvaluation>(WsMngStaffEvaluation.class);
        return util.exportExcel(list, "员工周期评估数据");
    }

    /**
     * 新增员工周期评估
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存员工周期评估
     */
    @RequiresPermissions("ws:evaluation:add")
    @Log(title = "员工周期评估", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        return toAjax(wsMngStaffEvaluationService.insertWsMngStaffEvaluation(wsMngStaffEvaluation));
    }

    /**
     * 修改员工周期评估
     */
    @RequiresPermissions("ws:evaluation:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        WsMngStaffEvaluation wsMngStaffEvaluation = wsMngStaffEvaluationService.selectWsMngStaffEvaluationById(id);
        mmap.put("wsMngStaffEvaluation", wsMngStaffEvaluation);
        return prefix + "/edit";
    }

    /**
     * 修改保存员工周期评估
     */
    @RequiresPermissions("ws:evaluation:edit")
    @Log(title = "员工周期评估", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        return toAjax(wsMngStaffEvaluationService.updateWsMngStaffEvaluation(wsMngStaffEvaluation));
    }

    /**
     * 删除员工周期评估
     */
    @RequiresPermissions("ws:evaluation:remove")
    @Log(title = "员工周期评估", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(wsMngStaffEvaluationService.deleteWsMngStaffEvaluationByIds(ids));
    }
}

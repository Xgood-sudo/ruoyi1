package com.ruoyi.web.controller.xnlmp;

import java.util.List;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.xnlmp.domain.MpChargingRules;
import com.ruoyi.xnlmp.service.IMpChargingRulesService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 收费规则Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/rules")
public class MpChargingRulesController extends BaseController
{
    private String prefix = "xnlmp/rules";

    @Autowired
    private IMpChargingRulesService mpChargingRulesService;

    @RequiresPermissions("xnlmp:rules:view")
    @GetMapping()
    public String rules()
    {
        return prefix + "/rules";
    }

    /**
     * 查询收费规则列表
     */
    @RequiresPermissions("xnlmp:rules:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpChargingRules mpChargingRules)
    {
        startPage();
        List<MpChargingRules> list = mpChargingRulesService.selectMpChargingRulesList(mpChargingRules);
        return getDataTable(list);
    }

    /**
     * 导出收费规则列表
     */
    @RequiresPermissions("xnlmp:rules:export")
    @Log(title = "收费规则", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpChargingRules mpChargingRules)
    {
        List<MpChargingRules> list = mpChargingRulesService.selectMpChargingRulesList(mpChargingRules);
        ExcelUtil<MpChargingRules> util = new ExcelUtil<MpChargingRules>(MpChargingRules.class);
        return util.exportExcel(list, "收费规则数据");
    }

    /**
     * 新增收费规则
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存收费规则
     */
    @RequiresPermissions("xnlmp:rules:add")
    @Log(title = "收费规则", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpChargingRules mpChargingRules)
    {
        return toAjax(mpChargingRulesService.insertMpChargingRules(mpChargingRules));
    }

    /**
     * 修改收费规则
     */
    @RequiresPermissions("xnlmp:rules:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpChargingRules mpChargingRules = mpChargingRulesService.selectMpChargingRulesById(id);
        mmap.put("mpChargingRules", mpChargingRules);
        return prefix + "/edit";
    }

    /**
     * 修改保存收费规则
     */
    @RequiresPermissions("xnlmp:rules:edit")
    @Log(title = "收费规则", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpChargingRules mpChargingRules)
    {
        return toAjax(mpChargingRulesService.updateMpChargingRules(mpChargingRules));
    }

    /**
     * 删除收费规则
     */
    @RequiresPermissions("xnlmp:rules:remove")
    @Log(title = "收费规则", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpChargingRulesService.deleteMpChargingRulesByIds(ids));
    }
}

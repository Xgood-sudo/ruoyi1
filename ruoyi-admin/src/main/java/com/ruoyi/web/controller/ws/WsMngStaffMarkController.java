package com.ruoyi.web.controller.ws;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.WsMngStaffMark;
import com.ruoyi.system.service.IWsMngStaffMarkService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 员工评分Controller
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
@Controller
@RequestMapping("/ws/mark")
public class WsMngStaffMarkController extends BaseController
{
    private String prefix = "ws/mark";

    @Autowired
    private IWsMngStaffMarkService wsMngStaffMarkService;

    @RequiresPermissions("ws:mark:view")
    @GetMapping()
    public String mark()
    {
        return prefix + "/mark";
    }

    /**
     * 查询员工评分列表
     */
    @RequiresPermissions("ws:mark:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(WsMngStaffMark wsMngStaffMark)
    {
        startPage();
        List<WsMngStaffMark> list = wsMngStaffMarkService.selectWsMngStaffMarkList(wsMngStaffMark);
        return getDataTable(list);
    }

    /**
     * 导出员工评分列表
     */
    @RequiresPermissions("ws:mark:export")
    @Log(title = "员工评分", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(WsMngStaffMark wsMngStaffMark)
    {
        List<WsMngStaffMark> list = wsMngStaffMarkService.selectWsMngStaffMarkList(wsMngStaffMark);
        ExcelUtil<WsMngStaffMark> util = new ExcelUtil<WsMngStaffMark>(WsMngStaffMark.class);
        return util.exportExcel(list, "员工评分数据");
    }

    /**
     * 新增员工评分
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存员工评分
     */
    @RequiresPermissions("ws:mark:add")
    @Log(title = "员工评分", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(WsMngStaffMark wsMngStaffMark)
    {
        return toAjax(wsMngStaffMarkService.insertWsMngStaffMark(wsMngStaffMark));
    }

    /**
     * 修改员工评分
     */
    @RequiresPermissions("ws:mark:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        WsMngStaffMark wsMngStaffMark = wsMngStaffMarkService.selectWsMngStaffMarkById(id);
        mmap.put("wsMngStaffMark", wsMngStaffMark);
        return prefix + "/edit";
    }

    /**
     * 修改保存员工评分
     */
    @RequiresPermissions("ws:mark:edit")
    @Log(title = "员工评分", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(WsMngStaffMark wsMngStaffMark)
    {
        return toAjax(wsMngStaffMarkService.updateWsMngStaffMark(wsMngStaffMark));
    }

    /**
     * 删除员工评分
     */
    @RequiresPermissions("ws:mark:remove")
    @Log(title = "员工评分", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(wsMngStaffMarkService.deleteWsMngStaffMarkByIds(ids));
    }
}

package com.ruoyi.web.controller.ws;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.WsMngProject;
import com.ruoyi.system.service.IWsMngProjectService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 给排水项目Controller
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
@Controller
@RequestMapping("/ws/project")
public class WsMngProjectController extends BaseController
{
    private String prefix = "ws/project";

    @Autowired
    private IWsMngProjectService wsMngProjectService;

    @RequiresPermissions("ws:project:view")
    @GetMapping()
    public String project()
    {
        return prefix + "/project";
    }

    /**
     * 查询给排水项目列表
     */
    @RequiresPermissions("ws:project:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(WsMngProject wsMngProject)
    {
        startPage();
        List<WsMngProject> list = wsMngProjectService.selectWsMngProjectList(wsMngProject);
        return getDataTable(list);
    }

    /**
     * 导出给排水项目列表
     */
    @RequiresPermissions("ws:project:export")
    @Log(title = "给排水项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(WsMngProject wsMngProject)
    {
        List<WsMngProject> list = wsMngProjectService.selectWsMngProjectList(wsMngProject);
        ExcelUtil<WsMngProject> util = new ExcelUtil<WsMngProject>(WsMngProject.class);
        return util.exportExcel(list, "给排水项目数据");
    }

    /**
     * 新增给排水项目
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存给排水项目
     */
    @RequiresPermissions("ws:project:add")
    @Log(title = "给排水项目", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(WsMngProject wsMngProject)
    {
        return toAjax(wsMngProjectService.insertWsMngProject(wsMngProject));
    }

    /**
     * 修改给排水项目
     */
    @RequiresPermissions("ws:project:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        WsMngProject wsMngProject = wsMngProjectService.selectWsMngProjectById(id);
        mmap.put("wsMngProject", wsMngProject);
        return prefix + "/edit";
    }

    /**
     * 修改保存给排水项目
     */
    @RequiresPermissions("ws:project:edit")
    @Log(title = "给排水项目", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(WsMngProject wsMngProject)
    {
        return toAjax(wsMngProjectService.updateWsMngProject(wsMngProject));
    }

    /**
     * 删除给排水项目
     */
    @RequiresPermissions("ws:project:remove")
    @Log(title = "给排水项目", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(wsMngProjectService.deleteWsMngProjectByIds(ids));
    }
}

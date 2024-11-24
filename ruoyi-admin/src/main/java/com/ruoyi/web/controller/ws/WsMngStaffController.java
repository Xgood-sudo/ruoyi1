package com.ruoyi.web.controller.ws;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.WsMngStaff;
import com.ruoyi.system.service.IWsMngStaffService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 员工Controller
 * 
 * @author ruoyi
 * @date 2024-11-14
 */
@Controller
@RequestMapping("/ws/staff")
public class WsMngStaffController extends BaseController
{
    private String prefix = "ws/staff";

    @Autowired
    private IWsMngStaffService wsMngStaffService;

    @RequiresPermissions("ws:staff:view")
    @GetMapping()
    public String staff()
    {
        return prefix + "/staff";
    }

    /**
     * 查询员工列表
     */
    @RequiresPermissions("ws:staff:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(WsMngStaff wsMngStaff)
    {
        startPage();
        List<WsMngStaff> list = wsMngStaffService.selectWsMngStaffList(wsMngStaff);

        return getDataTable(list);
    }

    /**
     * 导出员工列表
     */
    @RequiresPermissions("ws:staff:export")
    @Log(title = "员工", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(WsMngStaff wsMngStaff)
    {
        List<WsMngStaff> list = wsMngStaffService.selectWsMngStaffList(wsMngStaff);
        ExcelUtil<WsMngStaff> util = new ExcelUtil<WsMngStaff>(WsMngStaff.class);
        return util.exportExcel(list, "员工数据");
    }

    /**
     * 新增员工
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存员工
     */
    @RequiresPermissions("ws:staff:add")
    @Log(title = "员工", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(WsMngStaff wsMngStaff)
    {
        return toAjax(wsMngStaffService.insertWsMngStaff(wsMngStaff));
    }

    /**
     * 修改员工
     */
    @RequiresPermissions("ws:staff:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        WsMngStaff wsMngStaff = wsMngStaffService.selectWsMngStaffById(id);
        mmap.put("wsMngStaff", wsMngStaff);
        return prefix + "/edit";
    }

    /**
     * 修改保存员工
     */
    @RequiresPermissions("ws:staff:edit")
    @Log(title = "员工", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(WsMngStaff wsMngStaff)
    {
        return toAjax(wsMngStaffService.updateWsMngStaff(wsMngStaff));
    }

    /**
     * 删除员工
     */
    @RequiresPermissions("ws:staff:remove")
    @Log(title = "员工", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(wsMngStaffService.deleteWsMngStaffByIds(ids));
    }
}

package com.neuhis.his.controller;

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
import com.neuhis.his.domain.entity.BizJobSwitch;
import com.neuhis.his.service.IBizJobSwitchService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 任务开关管理Controller
 * 
 * @author zhangbin
 * @date 2024-05-10
 */
@Controller
@RequestMapping("/his/jobswitch")
public class BizJobSwitchController extends BaseController
{
    private String prefix = "his/jobswitch";

    @Autowired
    private IBizJobSwitchService bizJobSwitchService;

    @RequiresPermissions("his:jobswitch:view")
    @GetMapping()
    public String jobswitch()
    {
        return prefix + "/jobswitch";
    }

    /**
     * 查询任务开关管理列表
     */
    @RequiresPermissions("his:jobswitch:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(BizJobSwitch bizJobSwitch)
    {
        startPage();
        List<BizJobSwitch> list = bizJobSwitchService.selectBizJobSwitchList(bizJobSwitch);
        return getDataTable(list);
    }

    /**
     * 导出任务开关管理列表
     */
    @RequiresPermissions("his:jobswitch:export")
    @Log(title = "任务开关管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(BizJobSwitch bizJobSwitch)
    {
        List<BizJobSwitch> list = bizJobSwitchService.selectBizJobSwitchList(bizJobSwitch);
        ExcelUtil<BizJobSwitch> util = new ExcelUtil<BizJobSwitch>(BizJobSwitch.class);
        return util.exportExcel(list, "任务开关管理数据");
    }

    /**
     * 新增任务开关管理
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存任务开关管理
     */
    @RequiresPermissions("his:jobswitch:add")
    @Log(title = "任务开关管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(BizJobSwitch bizJobSwitch)
    {
        return toAjax(bizJobSwitchService.insertBizJobSwitch(bizJobSwitch));
    }

    /**
     * 修改任务开关管理
     */
    @RequiresPermissions("his:jobswitch:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        BizJobSwitch bizJobSwitch = bizJobSwitchService.selectBizJobSwitchById(id);
        mmap.put("bizJobSwitch", bizJobSwitch);
        return prefix + "/edit";
    }

    /**
     * 修改保存任务开关管理
     */
    @RequiresPermissions("his:jobswitch:edit")
    @Log(title = "任务开关管理", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(BizJobSwitch bizJobSwitch)
    {
        return toAjax(bizJobSwitchService.updateBizJobSwitch(bizJobSwitch));
    }

    /**
     * 删除任务开关管理
     */
    @RequiresPermissions("his:jobswitch:remove")
    @Log(title = "任务开关管理", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(bizJobSwitchService.deleteBizJobSwitchByIds(ids));
    }
}

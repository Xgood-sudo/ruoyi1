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
import com.ruoyi.xnlmp.domain.MpVip;
import com.ruoyi.xnlmp.service.IMpVipService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 会费管理Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/vip")
public class MpVipController extends BaseController
{
    private String prefix = "xnlmp/vip";

    @Autowired
    private IMpVipService mpVipService;

    @RequiresPermissions("xnlmp:vip:view")
    @GetMapping()
    public String vip()
    {
        return prefix + "/vip";
    }

    /**
     * 查询会费管理列表
     */
    @RequiresPermissions("xnlmp:vip:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpVip mpVip)
    {
        startPage();
        List<MpVip> list = mpVipService.selectMpVipList(mpVip);
        return getDataTable(list);
    }

    /**
     * 导出会费管理列表
     */
    @RequiresPermissions("xnlmp:vip:export")
    @Log(title = "会费管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpVip mpVip)
    {
        List<MpVip> list = mpVipService.selectMpVipList(mpVip);
        ExcelUtil<MpVip> util = new ExcelUtil<MpVip>(MpVip.class);
        return util.exportExcel(list, "会费管理数据");
    }

    /**
     * 新增会费管理
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存会费管理
     */
    @RequiresPermissions("xnlmp:vip:add")
    @Log(title = "会费管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpVip mpVip)
    {
        return toAjax(mpVipService.insertMpVip(mpVip));
    }

    /**
     * 修改会费管理
     */
    @RequiresPermissions("xnlmp:vip:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpVip mpVip = mpVipService.selectMpVipById(id);
        mmap.put("mpVip", mpVip);
        return prefix + "/edit";
    }

    /**
     * 修改保存会费管理
     */
    @RequiresPermissions("xnlmp:vip:edit")
    @Log(title = "会费管理", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpVip mpVip)
    {
        return toAjax(mpVipService.updateMpVip(mpVip));
    }

    /**
     * 删除会费管理
     */
    @RequiresPermissions("xnlmp:vip:remove")
    @Log(title = "会费管理", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpVipService.deleteMpVipByIds(ids));
    }
}

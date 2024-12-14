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
import com.ruoyi.xnlmp.domain.MpCheckInfo;
import com.ruoyi.xnlmp.service.IMpCheckInfoService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 核销Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/checkInfo")
public class MpCheckInfoController extends BaseController
{
    private String prefix = "xnlmp/checkInfo";

    @Autowired
    private IMpCheckInfoService mpCheckInfoService;

    @RequiresPermissions("xnlmp:info:view")
    @GetMapping()
    public String info()
    {
        return prefix + "/checkInfo";
    }

    /**
     * 查询核销列表
     */
    @RequiresPermissions("xnlmp:checkInfo:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpCheckInfo mpCheckInfo)
    {
        startPage();
        List<MpCheckInfo> list = mpCheckInfoService.selectMpCheckInfoList(mpCheckInfo);
        return getDataTable(list);
    }

    /**
     * 导出核销列表
     */
    @RequiresPermissions("xnlmp:checkInfo:export")
    @Log(title = "核销", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpCheckInfo mpCheckInfo)
    {
        List<MpCheckInfo> list = mpCheckInfoService.selectMpCheckInfoList(mpCheckInfo);
        ExcelUtil<MpCheckInfo> util = new ExcelUtil<MpCheckInfo>(MpCheckInfo.class);
        return util.exportExcel(list, "核销数据");
    }

    /**
     * 新增核销
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存核销
     */
    @RequiresPermissions("xnlmp:checkInfo:add")
    @Log(title = "核销", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpCheckInfo mpCheckInfo)
    {
        return toAjax(mpCheckInfoService.insertMpCheckInfo(mpCheckInfo));
    }

    /**
     * 修改核销
     */
    @RequiresPermissions("xnlmp:checkInfo:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpCheckInfo mpCheckInfo = mpCheckInfoService.selectMpCheckInfoById(id);
        mmap.put("mpCheckInfo", mpCheckInfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存核销
     */
    @RequiresPermissions("xnlmp:checkInfo:edit")
    @Log(title = "核销", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpCheckInfo mpCheckInfo)
    {
        return toAjax(mpCheckInfoService.updateMpCheckInfo(mpCheckInfo));
    }

    /**
     * 删除核销
     */
    @RequiresPermissions("xnlmp:checkInfo:remove")
    @Log(title = "核销", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpCheckInfoService.deleteMpCheckInfoByIds(ids));
    }
}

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
import com.ruoyi.xnlmp.domain.MpSpecialistInfo;
import com.ruoyi.xnlmp.service.IMpSpecialistInfoService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 专家信息Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/specialistInfo")
public class MpSpecialistInfoController extends BaseController
{
    private String prefix = "xnlmp/specialistInfo";

    @Autowired
    private IMpSpecialistInfoService mpSpecialistInfoService;

    @RequiresPermissions("xnlmp:specialistInfo:view")
    @GetMapping()
    public String info()
    {
        return prefix + "/specialistInfo";
    }

    /**
     * 查询专家信息列表
     */
    @RequiresPermissions("xnlmp:specialistInfo:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpSpecialistInfo mpSpecialistInfo)
    {
        startPage();
        List<MpSpecialistInfo> list = mpSpecialistInfoService.selectMpSpecialistInfoList(mpSpecialistInfo);
        return getDataTable(list);
    }

    /**
     * 导出专家信息列表
     */
    @RequiresPermissions("xnlmp:specialistInfo:export")
    @Log(title = "专家信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpSpecialistInfo mpSpecialistInfo)
    {
        List<MpSpecialistInfo> list = mpSpecialistInfoService.selectMpSpecialistInfoList(mpSpecialistInfo);
        ExcelUtil<MpSpecialistInfo> util = new ExcelUtil<MpSpecialistInfo>(MpSpecialistInfo.class);
        return util.exportExcel(list, "专家信息数据");
    }

    /**
     * 新增专家信息
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存专家信息
     */
    @RequiresPermissions("xnlmp:specialistInfo:add")
    @Log(title = "专家信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpSpecialistInfo mpSpecialistInfo)
    {
        return toAjax(mpSpecialistInfoService.insertMpSpecialistInfo(mpSpecialistInfo));
    }

    /**
     * 修改专家信息
     */
    @RequiresPermissions("xnlmp:specialistInfo:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpSpecialistInfo mpSpecialistInfo = mpSpecialistInfoService.selectMpSpecialistInfoById(id);
        mmap.put("mpSpecialistInfo", mpSpecialistInfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存专家信息
     */
    @RequiresPermissions("xnlmp:specialistInfo:edit")
    @Log(title = "专家信息", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpSpecialistInfo mpSpecialistInfo)
    {
        return toAjax(mpSpecialistInfoService.updateMpSpecialistInfo(mpSpecialistInfo));
    }

    /**
     * 删除专家信息
     */
    @RequiresPermissions("xnlmp:specialistInfo:remove")
    @Log(title = "专家信息", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpSpecialistInfoService.deleteMpSpecialistInfoByIds(ids));
    }
}

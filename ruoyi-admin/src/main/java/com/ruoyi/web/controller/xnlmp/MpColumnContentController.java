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
import com.ruoyi.xnlmp.domain.MpColumnContent;
import com.ruoyi.xnlmp.service.IMpColumnContentService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 栏目内容Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/content")
public class MpColumnContentController extends BaseController
{
    private String prefix = "xnlmp/content";

    @Autowired
    private IMpColumnContentService mpColumnContentService;

    @RequiresPermissions("xnlmp:content:view")
    @GetMapping()
    public String content()
    {
        return prefix + "/content";
    }

    /**
     * 查询栏目内容列表
     */
    @RequiresPermissions("xnlmp:content:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpColumnContent mpColumnContent)
    {
        startPage();
        List<MpColumnContent> list = mpColumnContentService.selectMpColumnContentList(mpColumnContent);
        return getDataTable(list);
    }

    /**
     * 导出栏目内容列表
     */
    @RequiresPermissions("xnlmp:content:export")
    @Log(title = "栏目内容", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpColumnContent mpColumnContent)
    {
        List<MpColumnContent> list = mpColumnContentService.selectMpColumnContentList(mpColumnContent);
        ExcelUtil<MpColumnContent> util = new ExcelUtil<MpColumnContent>(MpColumnContent.class);
        return util.exportExcel(list, "栏目内容数据");
    }

    /**
     * 新增栏目内容
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存栏目内容
     */
    @RequiresPermissions("xnlmp:content:add")
    @Log(title = "栏目内容", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpColumnContent mpColumnContent)
    {
        return toAjax(mpColumnContentService.insertMpColumnContent(mpColumnContent));
    }

    /**
     * 修改栏目内容
     */
    @RequiresPermissions("xnlmp:content:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpColumnContent mpColumnContent = mpColumnContentService.selectMpColumnContentById(id);
        mmap.put("mpColumnContent", mpColumnContent);
        return prefix + "/edit";
    }

    /**
     * 修改保存栏目内容
     */
    @RequiresPermissions("xnlmp:content:edit")
    @Log(title = "栏目内容", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpColumnContent mpColumnContent)
    {
        return toAjax(mpColumnContentService.updateMpColumnContent(mpColumnContent));
    }

    /**
     * 删除栏目内容
     */
    @RequiresPermissions("xnlmp:content:remove")
    @Log(title = "栏目内容", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpColumnContentService.deleteMpColumnContentByIds(ids));
    }
}

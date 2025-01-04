package com.ruoyi.web.controller.xnlmp;

import java.util.List;

import com.ruoyi.xnlmp.domain.MpColumnContentType;
import com.ruoyi.xnlmp.domain.MpProductInfo;
import com.ruoyi.xnlmp.service.IMpColumnContentTypeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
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
@Api(tags = "栏目内容")
@Controller
@RequestMapping("/xnlmp/content")
public class MpColumnContentController extends BaseController {
    private String prefix = "xnlmp/content";

    @Autowired
    private IMpColumnContentService mpColumnContentService;
    @Autowired
    private IMpColumnContentTypeService mpColumnContentTypeService;

    @RequiresPermissions("xnlmp:content:view")
    @GetMapping()
    public String content(ModelMap mmap) {
        List<MpColumnContentType> list = mpColumnContentTypeService.selectMpColumnContentTypeList(null);
        mmap.put("contentTypes",list);
        return prefix + "/content";
    }

    /**
     * 查询栏目内容列表
     */
    @RequiresPermissions("xnlmp:content:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpColumnContent mpColumnContent) {
        startPage();
        List<MpColumnContent> list = mpColumnContentService.selectMpColumnContentList(mpColumnContent);
        return getDataTable(list);
    }

    @GetMapping("/content/{id}")
    @ResponseBody
    @ApiOperation(value = "栏目内容详情")
    public AjaxResult details(@PathVariable("id") Long id)
    {
        MpColumnContent mpColumnContent = mpColumnContentService.selectMpColumnContentById(id);
        return success(mpColumnContent);
    }


    /**
     * 导出栏目内容列表
     */
    @RequiresPermissions("xnlmp:content:export")
    @Log(title = "栏目内容", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpColumnContent mpColumnContent) {
        List<MpColumnContent> list = mpColumnContentService.selectMpColumnContentList(mpColumnContent);
        ExcelUtil<MpColumnContent> util = new ExcelUtil<MpColumnContent>(MpColumnContent.class);
        return util.exportExcel(list, "栏目内容数据");
    }

    /**
     * 新增栏目内容
     */
    @GetMapping("/add")
    public String add(ModelMap modelMap) {
        List<MpColumnContentType> list = mpColumnContentTypeService.selectMpColumnContentTypeList(null);
        modelMap.put("contentTypes",list);
        return prefix + "/add";
    }

    /**
     * 新增保存栏目内容
     */
    @RequiresPermissions("xnlmp:content:add")
    @Log(title = "栏目内容", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpColumnContent mpColumnContent) {
        return toAjax(mpColumnContentService.insertMpColumnContent(mpColumnContent));
    }

    /**
     * 修改栏目内容
     */
    @RequiresPermissions("xnlmp:content:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        MpColumnContent mpColumnContent = mpColumnContentService.selectMpColumnContentById(id);
        List<MpColumnContentType> list = mpColumnContentTypeService.selectMpColumnContentTypeList(null);
        mmap.put("contentTypes",list);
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
    public AjaxResult editSave(MpColumnContent mpColumnContent) {
        return toAjax(mpColumnContentService.updateMpColumnContent(mpColumnContent));
    }

    /**
     * 删除栏目内容
     */
    @RequiresPermissions("xnlmp:content:remove")
    @Log(title = "栏目内容", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mpColumnContentService.deleteMpColumnContentByIds(ids));
    }

    @ResponseBody
    @PostMapping("/coreList")
    @ApiOperation(value = "核心产品列表")
    public TableDataInfo coreList(@RequestBody MpColumnContent mpColumnContent) {
        startPage();
        List<MpColumnContent> list = mpColumnContentService.mpList(mpColumnContent);
        return getDataTable(list);
    }

    @ApiOperation(value = "栏目内容列表")
    @PostMapping("/mpList")
    @ResponseBody
    public TableDataInfo mpList(@RequestBody MpColumnContent mpColumnContent) {
        startPage();
        List<MpColumnContent> list = mpColumnContentService.selectMpColumnContentList(mpColumnContent);
        return getDataTable(list);
    }
}

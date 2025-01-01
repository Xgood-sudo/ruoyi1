package com.ruoyi.web.controller.xnlmp;

import java.util.List;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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
import com.ruoyi.xnlmp.domain.MpColumnContentType;
import com.ruoyi.xnlmp.service.IMpColumnContentTypeService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 栏目分类Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@Api(tags = "栏目分类")
@RequestMapping("/xnlmp/type")
public class MpColumnContentTypeController extends BaseController
{
    private String prefix = "xnlmp/type";

    @Autowired
    private IMpColumnContentTypeService mpColumnContentTypeService;

    @RequiresPermissions("xnlmp:type:view")
    @GetMapping()
    public String type()
    {
        return prefix + "/type";
    }

    /**
     * 查询栏目分类列表
     */
    @ApiOperation(value = "查询栏目分类列表")
    @PostMapping("/pmList")
    @ResponseBody
    public TableDataInfo pmList(MpColumnContentType mpColumnContentType)
    {
        startPage();
        List<MpColumnContentType> list = mpColumnContentTypeService.selectMpColumnContentTypeListAll();
        return getDataTable(list);
    }

    @PostMapping("/list")
    @RequiresPermissions("xnlmp:type:list")
    @ResponseBody
    public TableDataInfo list(MpColumnContentType mpColumnContentType)
    {
        startPage();
        List<MpColumnContentType> list = mpColumnContentTypeService.selectMpColumnContentTypeList(mpColumnContentType);
        return getDataTable(list);
    }

    /**
     * 导出栏目分类列表
     */
    @RequiresPermissions("xnlmp:type:export")
    @Log(title = "栏目分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpColumnContentType mpColumnContentType)
    {
        List<MpColumnContentType> list = mpColumnContentTypeService.selectMpColumnContentTypeList(mpColumnContentType);
        ExcelUtil<MpColumnContentType> util = new ExcelUtil<MpColumnContentType>(MpColumnContentType.class);
        return util.exportExcel(list, "栏目分类数据");
    }

    /**
     * 新增栏目分类
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存栏目分类
     */
    @RequiresPermissions("xnlmp:type:add")
    @Log(title = "栏目分类", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpColumnContentType mpColumnContentType)
    {
        return toAjax(mpColumnContentTypeService.insertMpColumnContentType(mpColumnContentType));
    }

    /**
     * 修改栏目分类
     */
    @RequiresPermissions("xnlmp:type:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpColumnContentType mpColumnContentType = mpColumnContentTypeService.selectMpColumnContentTypeById(id);
        mmap.put("mpColumnContentType", mpColumnContentType);
        return prefix + "/edit";
    }

    /**
     * 修改保存栏目分类
     */
    @RequiresPermissions("xnlmp:type:edit")
    @Log(title = "栏目分类", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpColumnContentType mpColumnContentType)
    {
        return toAjax(mpColumnContentTypeService.updateMpColumnContentType(mpColumnContentType));
    }

    /**
     * 删除栏目分类
     */
    @RequiresPermissions("xnlmp:type:remove")
    @Log(title = "栏目分类", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpColumnContentTypeService.deleteMpColumnContentTypeByIds(ids));
    }
}

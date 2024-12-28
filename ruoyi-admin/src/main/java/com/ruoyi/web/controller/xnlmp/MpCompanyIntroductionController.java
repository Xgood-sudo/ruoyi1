package com.ruoyi.web.controller.xnlmp;

import java.util.List;

import com.ruoyi.xnlmp.domain.MpColumnContent;
import com.ruoyi.xnlmp.domain.MpProductInfo;
import com.ruoyi.xnlmp.service.IMpColumnContentService;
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
import com.ruoyi.xnlmp.domain.MpCompanyIntroduction;
import com.ruoyi.xnlmp.service.IMpCompanyIntroductionService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 公司介绍Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@Api(tags = "公司介绍")
@RequestMapping("/xnlmp/introduction")
public class MpCompanyIntroductionController extends BaseController
{
    private String prefix = "xnlmp/introduction";
    @Autowired
    private IMpColumnContentService mpColumnContentService;
    @Autowired
    private IMpCompanyIntroductionService mpCompanyIntroductionService;

    @RequiresPermissions("xnlmp:introduction:view")
    @GetMapping()
    public String introduction()
    {
        return prefix + "/introduction";
    }

    /**
     * 查询公司介绍列表
     */
    @RequiresPermissions("xnlmp:introduction:list")
    @ApiOperation(value = "查询公司介绍列表")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpColumnContent mpColumnContent) {
        startPage();
        mpColumnContent.setType(5L);
        List<MpColumnContent> list = mpColumnContentService.selectMpColumnContentList(mpColumnContent);
        return getDataTable(list);
    }

    @RequiresPermissions("xnlmp:introduction:details")
    @GetMapping("/details/{id}")
    @ResponseBody
    @ApiOperation(value = "产品信息详情")
    public AjaxResult details(@PathVariable("id") Long id)
    {
        MpColumnContent content = mpColumnContentService.selectMpColumnContentById(id);
        return success(content);
    }

    /**
     * 导出公司介绍列表
     */
    @RequiresPermissions("xnlmp:introduction:export")
    @Log(title = "公司介绍", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpCompanyIntroduction mpCompanyIntroduction)
    {
        List<MpCompanyIntroduction> list = mpCompanyIntroductionService.selectMpCompanyIntroductionList(mpCompanyIntroduction);
        ExcelUtil<MpCompanyIntroduction> util = new ExcelUtil<MpCompanyIntroduction>(MpCompanyIntroduction.class);
        return util.exportExcel(list, "公司介绍数据");
    }

    /**
     * 新增公司介绍
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存公司介绍
     */
    @RequiresPermissions("xnlmp:introduction:add")
    @Log(title = "公司介绍", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpCompanyIntroduction mpCompanyIntroduction)
    {
        return toAjax(mpCompanyIntroductionService.insertMpCompanyIntroduction(mpCompanyIntroduction));
    }

    /**
     * 修改公司介绍
     */
    @RequiresPermissions("xnlmp:introduction:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpCompanyIntroduction mpCompanyIntroduction = mpCompanyIntroductionService.selectMpCompanyIntroductionById(id);
        mmap.put("mpCompanyIntroduction", mpCompanyIntroduction);
        return prefix + "/edit";
    }

    /**
     * 修改保存公司介绍
     */
    @RequiresPermissions("xnlmp:introduction:edit")
    @Log(title = "公司介绍", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpCompanyIntroduction mpCompanyIntroduction)
    {
        return toAjax(mpCompanyIntroductionService.updateMpCompanyIntroduction(mpCompanyIntroduction));
    }

    /**
     * 删除公司介绍
     */
    @RequiresPermissions("xnlmp:introduction:remove")
    @Log(title = "公司介绍", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpCompanyIntroductionService.deleteMpCompanyIntroductionByIds(ids));
    }
}

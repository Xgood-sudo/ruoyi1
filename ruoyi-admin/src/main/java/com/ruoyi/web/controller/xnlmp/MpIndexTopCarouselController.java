package com.ruoyi.web.controller.xnlmp;

import java.util.List;

import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.xnlmp.domain.MpIndexTopCarousel;
import com.ruoyi.xnlmp.service.IMpIndexTopCarouselService;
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
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 首页轮播图Controller
 *
 * @author ruoyi
 * @date 2025-01-05
 */
@Controller
@Api(tags = "轮播图")
@RequestMapping("/xnlmp/carousel")
public class MpIndexTopCarouselController extends BaseController {
    private String prefix = "xnlmp/carousel";

    @Autowired
    private IMpIndexTopCarouselService mpIndexTopCarouselService;

    @RequiresPermissions("xnlmp:carousel:view")
    @GetMapping()
    public String carousel() {
        return prefix + "/carousel";
    }

    /**
     * 查询首页轮播图列表
     */
    @RequiresPermissions("xnlmp:carousel:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpIndexTopCarousel mpIndexTopCarousel) {
        startPage();
        List<MpIndexTopCarousel> list = mpIndexTopCarouselService.selectMpIndexTopCarouselList(mpIndexTopCarousel);
        return getDataTable(list);
    }

    /**
     * 导出首页轮播图列表
     */
    @RequiresPermissions("xnlmp:carousel:export")
    @Log(title = "首页轮播图", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpIndexTopCarousel mpIndexTopCarousel) {
        List<MpIndexTopCarousel> list = mpIndexTopCarouselService.selectMpIndexTopCarouselList(mpIndexTopCarousel);
        ExcelUtil<MpIndexTopCarousel> util = new ExcelUtil<MpIndexTopCarousel>(MpIndexTopCarousel.class);
        return util.exportExcel(list, "首页轮播图数据");
    }

    /**
     * 新增首页轮播图
     */
    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }

    /**
     * 新增保存首页轮播图
     */
    @RequiresPermissions("xnlmp:carousel:add")
    @Log(title = "首页轮播图", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpIndexTopCarousel mpIndexTopCarousel) {
        return toAjax(mpIndexTopCarouselService.insertMpIndexTopCarousel(mpIndexTopCarousel));
    }

    /**
     * 修改首页轮播图
     */
    @RequiresPermissions("xnlmp:carousel:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        MpIndexTopCarousel mpIndexTopCarousel = mpIndexTopCarouselService.selectMpIndexTopCarouselById(id);
        mmap.put("mpIndexTopCarousel", mpIndexTopCarousel);
        return prefix + "/edit";
    }

    /**
     * 修改保存首页轮播图
     */
    @RequiresPermissions("xnlmp:carousel:edit")
    @Log(title = "首页轮播图", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpIndexTopCarousel mpIndexTopCarousel) {
        return toAjax(mpIndexTopCarouselService.updateMpIndexTopCarousel(mpIndexTopCarousel));
    }

    /**
     * 删除首页轮播图
     */
    @RequiresPermissions("xnlmp:carousel:remove")
    @Log(title = "首页轮播图", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mpIndexTopCarouselService.deleteMpIndexTopCarouselByIds(ids));
    }

    @PostMapping("/mpList")
    @ResponseBody
    @ApiOperation("轮播图列表")
    public TableDataInfo mpList() {
        List<MpIndexTopCarousel> list = mpIndexTopCarouselService.selectMpIndexTopCarouselList(null);
        return getDataTable(list);
    }
}

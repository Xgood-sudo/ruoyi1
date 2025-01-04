package com.ruoyi.web.controller.xnlmp;

import java.util.List;
import java.util.stream.Collectors;
import com.ruoyi.xnlmp.domain.MpFile;
import com.ruoyi.xnlmp.domain.vo.MpProductInfoVO;
import com.ruoyi.xnlmp.service.IMpFileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.xnlmp.domain.MpProductInfo;
import com.ruoyi.xnlmp.service.IMpProductInfoService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品信息Controller
 *
 * @author ruoyi
 * @date 2024-12-14
 */
@Api(tags = "产品信息")
@Controller
@RequestMapping("/xnlmp/productInfo")
public class MpProductInfoController extends BaseController {
    private String prefix = "xnlmp/productInfo";

    @Autowired
    private IMpProductInfoService mpProductInfoService;

    @Autowired
    private IMpFileService mpFileServiceImpl;

    @RequiresPermissions("xnlmp:productInfo:view")
    @GetMapping()
    public String info() {
        return prefix + "/productInfo";
    }

    /**
     * 查询产品信息列表
     */
    @PostMapping("/list")
    @ApiOperation(value = "产品列表")
    @ResponseBody
    public TableDataInfo list(MpProductInfo mpProductInfo) {
        startPage();
        List<MpProductInfo> list = mpProductInfoService.selectMpProductInfoList(mpProductInfo);
        return getDataTable(list);
    }


    @GetMapping("/details/{id}")
    @ResponseBody
    @ApiOperation(value = "产品信息详情")
    public AjaxResult details(@PathVariable("id") Long id) {
        MpProductInfo mpProductInfo = mpProductInfoService.selectMpProductInfoById(id);
        MpFile mpFile = new MpFile();
        mpFile.setBizId(mpProductInfo.getId());
        mpFile.setBizType(2);
        List<MpFile> mpFiles = mpFileServiceImpl.selectMpFileList(mpFile);
        MpProductInfoVO vo = new MpProductInfoVO();
        BeanUtils.copyProperties(mpProductInfo,vo);
        vo.setSwiperList(mpFiles.stream().map(MpFile::getFilePath).collect(Collectors.toList()));
        return success(vo);
    }

    /**
     * 导出产品信息列表
     */
    @RequiresPermissions("xnlmp:productInfo:export")
    @Log(title = "产品信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpProductInfo mpProductInfo) {
        List<MpProductInfo> list = mpProductInfoService.selectMpProductInfoList(mpProductInfo);
        ExcelUtil<MpProductInfo> util = new ExcelUtil<MpProductInfo>(MpProductInfo.class);
        return util.exportExcel(list, "产品信息数据");
    }

    /**
     * 新增产品信息
     */
    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }

    /**
     * 新增保存产品信息
     */
    @RequiresPermissions("xnlmp:productInfo:add")
    @Log(title = "产品信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@ModelAttribute MpProductInfo mpProductInfo) {
        return toAjax(mpProductInfoService.insertMpProductInfo(mpProductInfo));
    }

    /**
     * 修改产品信息
     */
    @RequiresPermissions("xnlmp:productInfo:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        MpProductInfo mpProductInfo = mpProductInfoService.selectMpProductInfoById(id);
        MpFile mpFile = new MpFile();
        mpFile.setBizId(mpProductInfo.getId());
        mpFile.setBizType(2);
        List<MpFile> mpFiles = mpFileServiceImpl.selectMpFileList(mpFile);
        mmap.put("mpFiles", mpFiles);
        mmap.put("mpProductInfo", mpProductInfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存产品信息
     */
    @RequiresPermissions("xnlmp:productInfo:edit")
    @Log(title = "产品信息", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpProductInfo mpProductInfo) {
        return toAjax(mpProductInfoService.updateMpProductInfo(mpProductInfo));
    }

    /**
     * 删除产品信息
     */
    @RequiresPermissions("xnlmp:productInfo:remove")
    @Log(title = "产品信息", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mpProductInfoService.deleteMpProductInfoByIds(ids));
    }


}

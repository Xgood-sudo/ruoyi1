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
@Controller
@RequestMapping("/xnlmp/productInfo")
public class MpProductInfoController extends BaseController
{
    private String prefix = "xnlmp/productInfo";

    @Autowired
    private IMpProductInfoService mpProductInfoService;

    @RequiresPermissions("xnlmp:productInfo:view")
    @GetMapping()
    public String info()
    {
        return prefix + "/productInfo";
    }

    /**
     * 查询产品信息列表
     */
    @RequiresPermissions("xnlmp:productInfo:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpProductInfo mpProductInfo)
    {
        startPage();
        List<MpProductInfo> list = mpProductInfoService.selectMpProductInfoList(mpProductInfo);
        return getDataTable(list);
    }

    /**
     * 导出产品信息列表
     */
    @RequiresPermissions("xnlmp:productInfo:export")
    @Log(title = "产品信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpProductInfo mpProductInfo)
    {
        List<MpProductInfo> list = mpProductInfoService.selectMpProductInfoList(mpProductInfo);
        ExcelUtil<MpProductInfo> util = new ExcelUtil<MpProductInfo>(MpProductInfo.class);
        return util.exportExcel(list, "产品信息数据");
    }

    /**
     * 新增产品信息
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存产品信息
     */
    @RequiresPermissions("xnlmp:productInfo:add")
    @Log(title = "产品信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpProductInfo mpProductInfo)
    {
        return toAjax(mpProductInfoService.insertMpProductInfo(mpProductInfo));
    }

    /**
     * 修改产品信息
     */
    @RequiresPermissions("xnlmp:productInfo:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpProductInfo mpProductInfo = mpProductInfoService.selectMpProductInfoById(id);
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
    public AjaxResult editSave(MpProductInfo mpProductInfo)
    {
        return toAjax(mpProductInfoService.updateMpProductInfo(mpProductInfo));
    }

    /**
     * 删除产品信息
     */
    @RequiresPermissions("xnlmp:productInfo:remove")
    @Log(title = "产品信息", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpProductInfoService.deleteMpProductInfoByIds(ids));
    }
}

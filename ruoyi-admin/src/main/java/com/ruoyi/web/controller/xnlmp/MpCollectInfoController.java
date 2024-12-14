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
import com.ruoyi.xnlmp.domain.MpCollectInfo;
import com.ruoyi.xnlmp.service.IMpCollectInfoService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 收藏信息Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/collectInfo")
public class MpCollectInfoController extends BaseController
{
    private String prefix = "xnlmp/collectInfo";

    @Autowired
    private IMpCollectInfoService mpCollectInfoService;

    @RequiresPermissions("xnlmp:collectInfo:view")
    @GetMapping()
    public String info()
    {
        return prefix + "/info";
    }

    /**
     * 查询收藏信息列表
     */
    @RequiresPermissions("xnlmp:collectInfo:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpCollectInfo mpCollectInfo)
    {
        startPage();
        List<MpCollectInfo> list = mpCollectInfoService.selectMpCollectInfoList(mpCollectInfo);
        return getDataTable(list);
    }

    /**
     * 导出收藏信息列表
     */
    @RequiresPermissions("xnlmp:collectInfo:export")
    @Log(title = "收藏信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpCollectInfo mpCollectInfo)
    {
        List<MpCollectInfo> list = mpCollectInfoService.selectMpCollectInfoList(mpCollectInfo);
        ExcelUtil<MpCollectInfo> util = new ExcelUtil<MpCollectInfo>(MpCollectInfo.class);
        return util.exportExcel(list, "收藏信息数据");
    }

    /**
     * 新增收藏信息
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存收藏信息
     */
    @RequiresPermissions("xnlmp:collectInfo:add")
    @Log(title = "收藏信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpCollectInfo mpCollectInfo)
    {
        return toAjax(mpCollectInfoService.insertMpCollectInfo(mpCollectInfo));
    }

    /**
     * 修改收藏信息
     */
    @RequiresPermissions("xnlmp:collectInfo:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpCollectInfo mpCollectInfo = mpCollectInfoService.selectMpCollectInfoById(id);
        mmap.put("mpCollectInfo", mpCollectInfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存收藏信息
     */
    @RequiresPermissions("xnlmp:collectInfo:edit")
    @Log(title = "收藏信息", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpCollectInfo mpCollectInfo)
    {
        return toAjax(mpCollectInfoService.updateMpCollectInfo(mpCollectInfo));
    }

    /**
     * 删除收藏信息
     */
    @RequiresPermissions("xnlmp:collectInfo:remove")
    @Log(title = "收藏信息", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpCollectInfoService.deleteMpCollectInfoByIds(ids));
    }
}

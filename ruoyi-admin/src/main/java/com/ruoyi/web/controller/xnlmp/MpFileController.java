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
import com.ruoyi.xnlmp.domain.MpFile;
import com.ruoyi.xnlmp.service.IMpFileService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 文件Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/file")
public class MpFileController extends BaseController
{
    private String prefix = "xnlmp/file";

    @Autowired
    private IMpFileService mpFileService;

    @RequiresPermissions("xnlmp:file:view")
    @GetMapping()
    public String file()
    {
        return prefix + "/file";
    }

    /**
     * 查询文件列表
     */
    @RequiresPermissions("xnlmp:file:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpFile mpFile)
    {
        startPage();
        List<MpFile> list = mpFileService.selectMpFileList(mpFile);
        return getDataTable(list);
    }

    /**
     * 导出文件列表
     */
    @RequiresPermissions("xnlmp:file:export")
    @Log(title = "文件", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpFile mpFile)
    {
        List<MpFile> list = mpFileService.selectMpFileList(mpFile);
        ExcelUtil<MpFile> util = new ExcelUtil<MpFile>(MpFile.class);
        return util.exportExcel(list, "文件数据");
    }

    /**
     * 新增文件
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存文件
     */
    @RequiresPermissions("xnlmp:file:add")
    @Log(title = "文件", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpFile mpFile)
    {
        return toAjax(mpFileService.insertMpFile(mpFile));
    }

    /**
     * 修改文件
     */
    @RequiresPermissions("xnlmp:file:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpFile mpFile = mpFileService.selectMpFileById(id);
        mmap.put("mpFile", mpFile);
        return prefix + "/edit";
    }

    /**
     * 修改保存文件
     */
    @RequiresPermissions("xnlmp:file:edit")
    @Log(title = "文件", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpFile mpFile)
    {
        return toAjax(mpFileService.updateMpFile(mpFile));
    }

    /**
     * 删除文件
     */
    @RequiresPermissions("xnlmp:file:remove")
    @Log(title = "文件", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpFileService.deleteMpFileByIds(ids));
    }
}

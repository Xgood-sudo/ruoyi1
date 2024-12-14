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
import com.ruoyi.xnlmp.domain.MpMedicalExaminationReport;
import com.ruoyi.xnlmp.service.IMpMedicalExaminationReportService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 会员体检报告Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/report")
public class MpMedicalExaminationReportController extends BaseController
{
    private String prefix = "xnlmp/report";

    @Autowired
    private IMpMedicalExaminationReportService mpMedicalExaminationReportService;

    @RequiresPermissions("xnlmp:report:view")
    @GetMapping()
    public String report()
    {
        return prefix + "/report";
    }

    /**
     * 查询会员体检报告列表
     */
    @RequiresPermissions("xnlmp:report:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpMedicalExaminationReport mpMedicalExaminationReport)
    {
        startPage();
        List<MpMedicalExaminationReport> list = mpMedicalExaminationReportService.selectMpMedicalExaminationReportList(mpMedicalExaminationReport);
        return getDataTable(list);
    }

    /**
     * 导出会员体检报告列表
     */
    @RequiresPermissions("xnlmp:report:export")
    @Log(title = "会员体检报告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpMedicalExaminationReport mpMedicalExaminationReport)
    {
        List<MpMedicalExaminationReport> list = mpMedicalExaminationReportService.selectMpMedicalExaminationReportList(mpMedicalExaminationReport);
        ExcelUtil<MpMedicalExaminationReport> util = new ExcelUtil<MpMedicalExaminationReport>(MpMedicalExaminationReport.class);
        return util.exportExcel(list, "会员体检报告数据");
    }

    /**
     * 新增会员体检报告
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存会员体检报告
     */
    @RequiresPermissions("xnlmp:report:add")
    @Log(title = "会员体检报告", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpMedicalExaminationReport mpMedicalExaminationReport)
    {
        return toAjax(mpMedicalExaminationReportService.insertMpMedicalExaminationReport(mpMedicalExaminationReport));
    }

    /**
     * 修改会员体检报告
     */
    @RequiresPermissions("xnlmp:report:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpMedicalExaminationReport mpMedicalExaminationReport = mpMedicalExaminationReportService.selectMpMedicalExaminationReportById(id);
        mmap.put("mpMedicalExaminationReport", mpMedicalExaminationReport);
        return prefix + "/edit";
    }

    /**
     * 修改保存会员体检报告
     */
    @RequiresPermissions("xnlmp:report:edit")
    @Log(title = "会员体检报告", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpMedicalExaminationReport mpMedicalExaminationReport)
    {
        return toAjax(mpMedicalExaminationReportService.updateMpMedicalExaminationReport(mpMedicalExaminationReport));
    }

    /**
     * 删除会员体检报告
     */
    @RequiresPermissions("xnlmp:report:remove")
    @Log(title = "会员体检报告", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpMedicalExaminationReportService.deleteMpMedicalExaminationReportByIds(ids));
    }
}

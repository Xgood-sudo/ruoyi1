package com.ruoyi.web.controller.xnlmp;

import java.util.List;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.web.constant.XnlMpConstant;
import com.ruoyi.xnlmp.domain.vo.MedicalExaminationReportVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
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
@Api(tags = "体检")
@RequestMapping("/xnlmp/report")
public class MpMedicalExaminationReportController extends BaseController {
    private String prefix = "xnlmp/report";

    @Autowired
    private IMpMedicalExaminationReportService mpMedicalExaminationReportService;

    @Autowired
    private ISysUserService userServiceImpl;

    @RequiresPermissions("xnlmp:report:view")
    @GetMapping()
    public String report(ModelMap mmap) {
        SysUser user = new SysUser();
        user.setUserType(XnlMpConstant.USER_TYPE_MEMBER);
        List<SysUser> sysUsers = userServiceImpl.selectUserList(user);
        mmap.put("users", sysUsers);
        return prefix + "/report";
    }

    /**
     * 查询会员体检报告列表
     */
    @RequiresPermissions("xnlmp:report:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpMedicalExaminationReport mpMedicalExaminationReport) {
        startPage();
        List<MedicalExaminationReportVO> list = mpMedicalExaminationReportService.selectMpMedicalExaminationReportList(mpMedicalExaminationReport);
        return getDataTable(list);
    }


    /**
     * 导出会员体检报告列表
     */
    @RequiresPermissions("xnlmp:report:export")
    @Log(title = "会员体检报告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpMedicalExaminationReport mpMedicalExaminationReport) {
        List<MedicalExaminationReportVO> list = mpMedicalExaminationReportService.selectMpMedicalExaminationReportList(mpMedicalExaminationReport);
        ExcelUtil<MedicalExaminationReportVO> util = new ExcelUtil<MedicalExaminationReportVO>(MedicalExaminationReportVO.class);
        return util.exportExcel(list, "会员体检报告数据");
    }

    /**
     * 新增会员体检报告
     */
    @GetMapping("/add")
    public String add(ModelMap mmap) {
        SysUser user = new SysUser();
        user.setUserType(XnlMpConstant.USER_TYPE_MEMBER);
        List<SysUser> sysUsers = userServiceImpl.selectUserList(user);
        mmap.put("users", sysUsers);
        return prefix + "/add";
    }

    /**
     * 新增保存会员体检报告
     */
    @RequiresPermissions("xnlmp:report:add")
    @Log(title = "会员体检报告", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpMedicalExaminationReport mpMedicalExaminationReport) {

        return toAjax(mpMedicalExaminationReportService.insertMpMedicalExaminationReport(mpMedicalExaminationReport));
    }

    /**
     * 修改会员体检报告
     */
    @RequiresPermissions("xnlmp:report:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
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
    public AjaxResult editSave(MpMedicalExaminationReport mpMedicalExaminationReport) {
        return toAjax(mpMedicalExaminationReportService.updateMpMedicalExaminationReport(mpMedicalExaminationReport));
    }

    /**
     * 删除会员体检报告
     */
    @RequiresPermissions("xnlmp:report:remove")
    @Log(title = "会员体检报告", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mpMedicalExaminationReportService.deleteMpMedicalExaminationReportByIds(ids));
    }

    @RequiresPermissions("xnlmp:report:myList")
    @PostMapping("/myList")
    @ResponseBody
    @ApiOperation(value = "我的体检记录")
    public TableDataInfo myList(@RequestBody MpMedicalExaminationReport mpMedicalExaminationReport) {
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        mpMedicalExaminationReport.setUserId(principal.getUserId());
        startPage();
        List<MedicalExaminationReportVO> list = mpMedicalExaminationReportService.selectMpMedicalExaminationReportList(mpMedicalExaminationReport);
        return getDataTable(list);
    }
}

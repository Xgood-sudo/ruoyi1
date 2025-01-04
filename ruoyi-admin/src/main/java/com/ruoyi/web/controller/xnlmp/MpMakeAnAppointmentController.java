package com.ruoyi.web.controller.xnlmp;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.web.constant.XnlMpConstant;
import com.ruoyi.xnlmp.domain.MpProductInfo;
import com.ruoyi.xnlmp.domain.MpSpecialistInfo;
import com.ruoyi.xnlmp.service.IMpProductInfoService;
import com.ruoyi.xnlmp.service.IMpSpecialistInfoService;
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
import com.ruoyi.xnlmp.domain.MpMakeAnAppointment;
import com.ruoyi.xnlmp.service.IMpMakeAnAppointmentService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 预约信息Controller
 *
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@Api(tags = "预约")
@RequestMapping("/xnlmp/appointment")
public class MpMakeAnAppointmentController extends BaseController {
    private String prefix = "xnlmp/appointment";
    @Autowired
    private IMpSpecialistInfoService mpSpecialistInfoService;
    @Autowired
    private IMpMakeAnAppointmentService mpMakeAnAppointmentService;
    @Autowired
    private IMpProductInfoService mpProductInfoService;
    @Autowired
    private ISysUserService userService;

    @RequiresPermissions("xnlmp:appointment:view")
    @GetMapping()
    public String appointment(ModelMap mmap) {
        getView(mmap);
        return prefix + "/appointment";
    }

    /**
     * 查询预约信息列表
     */
    @RequiresPermissions("xnlmp:appointment:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpMakeAnAppointment mpMakeAnAppointment) {
        startPage();
        List<MpMakeAnAppointment> list = mpMakeAnAppointmentService.selectMpMakeAnAppointmentList(mpMakeAnAppointment);
        return getDataTable(list);
    }

    /**
     * 导出预约信息列表
     */
    @RequiresPermissions("xnlmp:appointment:export")
    @Log(title = "预约信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpMakeAnAppointment mpMakeAnAppointment) {
        List<MpMakeAnAppointment> list = mpMakeAnAppointmentService.selectMpMakeAnAppointmentList(mpMakeAnAppointment);
        ExcelUtil<MpMakeAnAppointment> util = new ExcelUtil<MpMakeAnAppointment>(MpMakeAnAppointment.class);
        return util.exportExcel(list, "预约信息数据");
    }

    /**
     * 新增预约信息
     */
    @GetMapping("/add")
    public String add( ModelMap mmap) {
        getView(mmap);
        return prefix + "/add";
    }

    private void getView(ModelMap mmap) {
        List<MpSpecialistInfo> specialistInfoList = mpSpecialistInfoService.selectMpSpecialistInfoList(null);
        List<MpProductInfo> productInfoList = mpProductInfoService.selectMpProductInfoList(null);
        SysUser user = new SysUser();
        user.setUserType(XnlMpConstant.USER_TYPE_MEMBER);
        List<SysUser> userList = userService.selectUserList(user);
        List<SysUser> collect = userList.stream().filter(x -> Objects.nonNull(x.getRealName())).collect(Collectors.toList());
        mmap.put("specialistInfoList",specialistInfoList);
        mmap.put("productInfoList",productInfoList);
        mmap.put("userList",collect);
    }


    @RequiresPermissions("xnlmp:appointment:add")
    @Log(title = "预约信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpMakeAnAppointment mpMakeAnAppointment) {
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        mpMakeAnAppointment.setCreateUserId(principal.getUserId());
        mpMakeAnAppointment.setStatus(XnlMpConstant.USER_APPOINTMENT_STATUS_PASSED);
        SysUser sysUser = userService.selectUserById(Long.parseLong(mpMakeAnAppointment.getMakeAnAppointmentName()));
        mpMakeAnAppointment.setPhone(sysUser.getPhonenumber());
        return toAjax(mpMakeAnAppointmentService.insertMpMakeAnAppointment(mpMakeAnAppointment));
    }

    /**
     * 修改预约信息
     */
    @RequiresPermissions("xnlmp:appointment:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {

        MpMakeAnAppointment mpMakeAnAppointment = mpMakeAnAppointmentService.selectMpMakeAnAppointmentById(id);
        getView(mmap);
        mmap.put("mpMakeAnAppointment", mpMakeAnAppointment);
        return prefix + "/edit";
    }

    /**
     * 修改保存预约信息
     */
    @RequiresPermissions("xnlmp:appointment:edit")
    @Log(title = "预约信息", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpMakeAnAppointment mpMakeAnAppointment) {
        SysUser sysUser = userService.selectUserById(Long.parseLong(mpMakeAnAppointment.getMakeAnAppointmentName()));
        mpMakeAnAppointment.setPhone(sysUser.getPhonenumber());
        return toAjax(mpMakeAnAppointmentService.updateMpMakeAnAppointment(mpMakeAnAppointment));
    }

    /**
     * 删除预约信息
     */
    @RequiresPermissions("xnlmp:appointment:remove")
    @Log(title = "预约信息", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mpMakeAnAppointmentService.deleteMpMakeAnAppointmentByIds(ids));
    }


    /**
     * 新增保存预约信息
     */
    @RequiresPermissions("xnlmp:appointment:add")
    @Log(title = "预约信息", businessType = BusinessType.INSERT)
    @PostMapping("/reservation")
    @ApiOperation(value = "立即预约")
    @ResponseBody
    public AjaxResult reservation(@RequestBody MpMakeAnAppointment mpMakeAnAppointment) {
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        mpMakeAnAppointment.setCreateUserId(principal.getUserId());
        mpMakeAnAppointment.setStatus(XnlMpConstant.USER_APPOINTMENT_STATUS_PENDING_PROCESSING);
        return toAjax(mpMakeAnAppointmentService.insertMpMakeAnAppointment(mpMakeAnAppointment));
    }

    @RequiresPermissions("xnlmp:appointment:cancel")
    @Log(title = "取消预约", businessType = BusinessType.UPDATE)
    @ApiOperation(value = "取消预约")
    @PostMapping("/cancel/{id}")
    @ResponseBody
    public AjaxResult cancel(@PathVariable("id") Long id) {
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        MpMakeAnAppointment mpMakeAnAppointment = mpMakeAnAppointmentService.selectMpMakeAnAppointmentById(id);
        if (mpMakeAnAppointment != null && principal.getUserId().equals(mpMakeAnAppointment.getCreateUserId())) {
            mpMakeAnAppointment.setStatus(XnlMpConstant.USER_APPOINTMENT_STATUS_PENDING_CANCEL);
            return toAjax(mpMakeAnAppointmentService.updateMpMakeAnAppointment(mpMakeAnAppointment));
        }
        return error("取消失败");
    }

    @RequiresPermissions("xnlmp:appointment:myList")
    @PostMapping("/myList")
    @ApiOperation(value = "我的预约")
    @ResponseBody
    public TableDataInfo myList(@RequestBody MpMakeAnAppointment mpMakeAnAppointment) {
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        mpMakeAnAppointment.setCreateUserId(principal.getUserId());
        startPage();
        List<MpMakeAnAppointment> list = mpMakeAnAppointmentService.selectMpMakeAnAppointmentList(mpMakeAnAppointment);
        return getDataTable(list);
    }
}

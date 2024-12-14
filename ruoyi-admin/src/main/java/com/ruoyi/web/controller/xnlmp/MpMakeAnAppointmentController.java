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
@RequestMapping("/xnlmp/appointment")
public class MpMakeAnAppointmentController extends BaseController
{
    private String prefix = "xnlmp/appointment";

    @Autowired
    private IMpMakeAnAppointmentService mpMakeAnAppointmentService;

    @RequiresPermissions("xnlmp:appointment:view")
    @GetMapping()
    public String appointment()
    {
        return prefix + "/appointment";
    }

    /**
     * 查询预约信息列表
     */
    @RequiresPermissions("xnlmp:appointment:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpMakeAnAppointment mpMakeAnAppointment)
    {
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
    public AjaxResult export(MpMakeAnAppointment mpMakeAnAppointment)
    {
        List<MpMakeAnAppointment> list = mpMakeAnAppointmentService.selectMpMakeAnAppointmentList(mpMakeAnAppointment);
        ExcelUtil<MpMakeAnAppointment> util = new ExcelUtil<MpMakeAnAppointment>(MpMakeAnAppointment.class);
        return util.exportExcel(list, "预约信息数据");
    }

    /**
     * 新增预约信息
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存预约信息
     */
    @RequiresPermissions("xnlmp:appointment:add")
    @Log(title = "预约信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpMakeAnAppointment mpMakeAnAppointment)
    {
        return toAjax(mpMakeAnAppointmentService.insertMpMakeAnAppointment(mpMakeAnAppointment));
    }

    /**
     * 修改预约信息
     */
    @RequiresPermissions("xnlmp:appointment:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpMakeAnAppointment mpMakeAnAppointment = mpMakeAnAppointmentService.selectMpMakeAnAppointmentById(id);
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
    public AjaxResult editSave(MpMakeAnAppointment mpMakeAnAppointment)
    {
        return toAjax(mpMakeAnAppointmentService.updateMpMakeAnAppointment(mpMakeAnAppointment));
    }

    /**
     * 删除预约信息
     */
    @RequiresPermissions("xnlmp:appointment:remove")
    @Log(title = "预约信息", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpMakeAnAppointmentService.deleteMpMakeAnAppointmentByIds(ids));
    }
}

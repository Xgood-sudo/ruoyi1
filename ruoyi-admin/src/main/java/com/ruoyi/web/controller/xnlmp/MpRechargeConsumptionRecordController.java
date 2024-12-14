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
import com.ruoyi.xnlmp.domain.MpRechargeConsumptionRecord;
import com.ruoyi.xnlmp.service.IMpRechargeConsumptionRecordService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 充值、消费记录Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/record")
public class MpRechargeConsumptionRecordController extends BaseController
{
    private String prefix = "xnlmp/record";

    @Autowired
    private IMpRechargeConsumptionRecordService mpRechargeConsumptionRecordService;

    @RequiresPermissions("xnlmp:record:view")
    @GetMapping()
    public String record()
    {
        return prefix + "/record";
    }

    /**
     * 查询充值、消费记录列表
     */
    @RequiresPermissions("xnlmp:record:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpRechargeConsumptionRecord mpRechargeConsumptionRecord)
    {
        startPage();
        List<MpRechargeConsumptionRecord> list = mpRechargeConsumptionRecordService.selectMpRechargeConsumptionRecordList(mpRechargeConsumptionRecord);
        return getDataTable(list);
    }

    /**
     * 导出充值、消费记录列表
     */
    @RequiresPermissions("xnlmp:record:export")
    @Log(title = "充值、消费记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpRechargeConsumptionRecord mpRechargeConsumptionRecord)
    {
        List<MpRechargeConsumptionRecord> list = mpRechargeConsumptionRecordService.selectMpRechargeConsumptionRecordList(mpRechargeConsumptionRecord);
        ExcelUtil<MpRechargeConsumptionRecord> util = new ExcelUtil<MpRechargeConsumptionRecord>(MpRechargeConsumptionRecord.class);
        return util.exportExcel(list, "充值、消费记录数据");
    }

    /**
     * 新增充值、消费记录
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存充值、消费记录
     */
    @RequiresPermissions("xnlmp:record:add")
    @Log(title = "充值、消费记录", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpRechargeConsumptionRecord mpRechargeConsumptionRecord)
    {
        return toAjax(mpRechargeConsumptionRecordService.insertMpRechargeConsumptionRecord(mpRechargeConsumptionRecord));
    }

    /**
     * 修改充值、消费记录
     */
    @RequiresPermissions("xnlmp:record:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpRechargeConsumptionRecord mpRechargeConsumptionRecord = mpRechargeConsumptionRecordService.selectMpRechargeConsumptionRecordById(id);
        mmap.put("mpRechargeConsumptionRecord", mpRechargeConsumptionRecord);
        return prefix + "/edit";
    }

    /**
     * 修改保存充值、消费记录
     */
    @RequiresPermissions("xnlmp:record:edit")
    @Log(title = "充值、消费记录", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpRechargeConsumptionRecord mpRechargeConsumptionRecord)
    {
        return toAjax(mpRechargeConsumptionRecordService.updateMpRechargeConsumptionRecord(mpRechargeConsumptionRecord));
    }

    /**
     * 删除充值、消费记录
     */
    @RequiresPermissions("xnlmp:record:remove")
    @Log(title = "充值、消费记录", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpRechargeConsumptionRecordService.deleteMpRechargeConsumptionRecordByIds(ids));
    }
}

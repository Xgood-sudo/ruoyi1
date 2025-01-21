package com.neuhis.his.controller;

import java.util.List;

import cn.hutool.core.date.DateUtil;
import com.ruoyi.common.utils.StringUtils;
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
import com.neuhis.his.domain.entity.LogPushRecord;
import com.neuhis.his.service.ILogPushRecordService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 推送日志Controller
 * 
 * @author zhangbin
 * @date 2023-12-04
 */
@Controller
@RequestMapping("/his/pushrecord")
public class LogPushRecordController extends BaseController
{
    private String prefix = "his/pushrecord";

    @Autowired
    private ILogPushRecordService logPushRecordService;

    @RequiresPermissions("his:pushrecord:view")
    @GetMapping()
    public String pushrecord()
    {
        return prefix + "/pushrecord";
    }

    /**
     * 查询推送日志列表
     */
    @RequiresPermissions("his:pushrecord:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(LogPushRecord logPushRecord)
    {
        String beginTime = (String) logPushRecord.getParams().get("beginTime");
        if(StringUtils.isBlank(beginTime)){
            logPushRecord.getParams().put("beginTime", DateUtil.beginOfDay(DateUtil.date()).toString());
        }else{
            logPushRecord.getParams().put("beginTime",DateUtil.beginOfDay(DateUtil.parseDate(beginTime)).toString());
        }
        String endTime = (String) logPushRecord.getParams().get("endTime");
        if(StringUtils.isBlank(endTime)){
            logPushRecord.getParams().put("endTime",DateUtil.endOfDay(DateUtil.date()).toString());
        }else{
            logPushRecord.getParams().put("endTime",DateUtil.endOfDay(DateUtil.parseDate(endTime)).toString());
        }
        startPage();
        List<LogPushRecord> list = logPushRecordService.selectLogPushRecordList(logPushRecord);
        return getDataTable(list);
    }

    /**
     * 导出推送日志列表
     */
    @RequiresPermissions("his:pushrecord:export")
    @Log(title = "推送日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(LogPushRecord logPushRecord)
    {
        List<LogPushRecord> list = logPushRecordService.selectLogPushRecordList(logPushRecord);
        ExcelUtil<LogPushRecord> util = new ExcelUtil<LogPushRecord>(LogPushRecord.class);
        return util.exportExcel(list, "推送日志数据");
    }

    /**
     * 新增推送日志
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存推送日志
     */
    @RequiresPermissions("his:pushrecord:add")
    @Log(title = "推送日志", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(LogPushRecord logPushRecord)
    {
        return toAjax(logPushRecordService.insertLogPushRecord(logPushRecord));
    }

    /**
     * 修改推送日志
     */
    @RequiresPermissions("his:pushrecord:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        LogPushRecord logPushRecord = logPushRecordService.selectLogPushRecordById(id);
        mmap.put("logPushRecord", logPushRecord);
        return prefix + "/edit";
    }

    /**
     * 修改保存推送日志
     */
    @RequiresPermissions("his:pushrecord:edit")
    @Log(title = "推送日志", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(LogPushRecord logPushRecord)
    {
        return toAjax(logPushRecordService.updateLogPushRecord(logPushRecord));
    }

    /**
     * 删除推送日志
     */
    @RequiresPermissions("his:pushrecord:remove")
    @Log(title = "推送日志", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(logPushRecordService.deleteLogPushRecordByIds(ids));
    }
}

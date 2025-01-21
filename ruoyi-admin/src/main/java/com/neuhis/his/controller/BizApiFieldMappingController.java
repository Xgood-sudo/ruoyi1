package com.neuhis.his.controller;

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
import com.neuhis.his.domain.BizApiFieldMapping;
import com.neuhis.his.service.IBizApiFieldMappingService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 接口字段引射关系Controller
 * 
 * @author zhangbin
 * @date 2024-06-13
 */
@Controller
@RequestMapping("/his/fiedlmapping")
public class BizApiFieldMappingController extends BaseController
{
    private String prefix = "his/fiedlmapping";

    @Autowired
    private IBizApiFieldMappingService bizApiFieldMappingService;

    @RequiresPermissions("his:fiedlmapping:view")
    @GetMapping()
    public String fiedlmapping()
    {
        return prefix + "/fiedlmapping";
    }

    /**
     * 查询接口字段引射关系列表
     */
    @RequiresPermissions("his:fiedlmapping:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(BizApiFieldMapping bizApiFieldMapping)
    {
        startPage();
        List<BizApiFieldMapping> list = bizApiFieldMappingService.selectBizApiFieldMappingList(bizApiFieldMapping);
        return getDataTable(list);
    }

    /**
     * 导出接口字段引射关系列表
     */
    @RequiresPermissions("his:fiedlmapping:export")
    @Log(title = "接口字段引射关系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(BizApiFieldMapping bizApiFieldMapping)
    {
        List<BizApiFieldMapping> list = bizApiFieldMappingService.selectBizApiFieldMappingList(bizApiFieldMapping);
        ExcelUtil<BizApiFieldMapping> util = new ExcelUtil<BizApiFieldMapping>(BizApiFieldMapping.class);
        return util.exportExcel(list, "接口字段引射关系数据");
    }

    /**
     * 新增接口字段引射关系
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存接口字段引射关系
     */
    @RequiresPermissions("his:fiedlmapping:add")
    @Log(title = "接口字段引射关系", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(BizApiFieldMapping bizApiFieldMapping)
    {
        return toAjax(bizApiFieldMappingService.insertBizApiFieldMapping(bizApiFieldMapping));
    }

    /**
     * 修改接口字段引射关系
     */
    @RequiresPermissions("his:fiedlmapping:edit")
    @GetMapping("/edit/{mappingId}")
    public String edit(@PathVariable("mappingId") Long mappingId, ModelMap mmap)
    {
        BizApiFieldMapping bizApiFieldMapping = bizApiFieldMappingService.selectBizApiFieldMappingByMappingId(mappingId);
        mmap.put("bizApiFieldMapping", bizApiFieldMapping);
        return prefix + "/edit";
    }

    /**
     * 修改保存接口字段引射关系
     */
    @RequiresPermissions("his:fiedlmapping:edit")
    @Log(title = "接口字段引射关系", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(BizApiFieldMapping bizApiFieldMapping)
    {
        return toAjax(bizApiFieldMappingService.updateBizApiFieldMapping(bizApiFieldMapping));
    }

    /**
     * 删除接口字段引射关系
     */
    @RequiresPermissions("his:fiedlmapping:remove")
    @Log(title = "接口字段引射关系", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(bizApiFieldMappingService.deleteBizApiFieldMappingByMappingIds(ids));
    }
}

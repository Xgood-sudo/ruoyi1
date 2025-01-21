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
import com.neuhis.his.domain.entity.BizDict;
import com.neuhis.his.service.IBizDictService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 字典数据Controller
 * 
 * @author zhangbin
 * @date 2023-11-29
 */
@Controller
@RequestMapping("/his/bizdict")
public class BizDictController extends BaseController
{
    private String prefix = "his/bizdict";

    @Autowired
    private IBizDictService bizDictService;

    @RequiresPermissions("his:bizdict:view")
    @GetMapping()
    public String bizdict()
    {
        return prefix + "/bizdict";
    }

    /**
     * 查询字典数据列表
     */
    @RequiresPermissions("his:bizdict:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(BizDict bizDict)
    {
        startPage();
        List<BizDict> list = bizDictService.selectBizDictList(bizDict);
        return getDataTable(list);
    }

    /**
     * 导出字典数据列表
     */
    @RequiresPermissions("his:bizdict:export")
    @Log(title = "字典数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(BizDict bizDict)
    {
        List<BizDict> list = bizDictService.selectBizDictList(bizDict);
        ExcelUtil<BizDict> util = new ExcelUtil<BizDict>(BizDict.class);
        return util.exportExcel(list, "字典数据数据");
    }

    /**
     * 新增字典数据
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存字典数据
     */
    @RequiresPermissions("his:bizdict:add")
    @Log(title = "字典数据", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(BizDict bizDict)
    {
        return toAjax(bizDictService.insertBizDict(bizDict));
    }

    /**
     * 修改字典数据
     */
    @RequiresPermissions("his:bizdict:edit")
    @GetMapping("/edit/{dictCode}")
    public String edit(@PathVariable("dictCode") Long dictCode, ModelMap mmap)
    {
        BizDict bizDict = bizDictService.selectBizDictByDictCode(dictCode);
        mmap.put("bizDict", bizDict);
        return prefix + "/edit";
    }

    /**
     * 修改保存字典数据
     */
    @RequiresPermissions("his:bizdict:edit")
    @Log(title = "字典数据", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(BizDict bizDict)
    {
        return toAjax(bizDictService.updateBizDict(bizDict));
    }

    /**
     * 删除字典数据
     */
    @RequiresPermissions("his:bizdict:remove")
    @Log(title = "字典数据", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(bizDictService.deleteBizDictByDictCodes(ids));
    }
}

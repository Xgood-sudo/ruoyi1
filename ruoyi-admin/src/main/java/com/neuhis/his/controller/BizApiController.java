package com.neuhis.his.controller;

import java.util.List;

import com.p6spy.engine.spy.P6ModuleManager;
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
import com.neuhis.his.domain.BizApi;
import com.neuhis.his.service.IBizApiService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 接口信息Controller
 * 
 * @author zhangbin
 * @date 2024-06-13
 */
@Controller
@RequestMapping("/his/api")
public class BizApiController extends BaseController
{
    private String prefix = "his/api";

    @Autowired
    private IBizApiService bizApiService;

    @RequiresPermissions("his:api:view")
    @GetMapping()
    public String api()
    {
        return prefix + "/api";
    }

    /**
     * 查询接口信息列表
     */
    @RequiresPermissions("his:api:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(BizApi bizApi)
    {
        startPage();
        List<BizApi> list = bizApiService.selectBizApiList(bizApi);
        return getDataTable(list);
    }

    /**
     * 导出接口信息列表
     */
    @RequiresPermissions("his:api:export")
    @Log(title = "接口信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(BizApi bizApi)
    {
        List<BizApi> list = bizApiService.selectBizApiList(bizApi);
        ExcelUtil<BizApi> util = new ExcelUtil<BizApi>(BizApi.class);
        return util.exportExcel(list, "接口信息数据");
    }

    /**
     * 新增接口信息
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存接口信息
     */
    @RequiresPermissions("his:api:add")
    @Log(title = "接口信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(BizApi bizApi)
    {
        return toAjax(bizApiService.insertBizApi(bizApi));
    }

    /**
     * 修改接口信息
     */
    @RequiresPermissions("his:api:edit")
    @GetMapping("/edit/{apiId}")
    public String edit(@PathVariable("apiId") Long apiId, ModelMap mmap)
    {
        BizApi bizApi = bizApiService.selectBizApiByApiId(apiId);
        mmap.put("bizApi", bizApi);
        return prefix + "/edit";
    }

    /**
     * 修改保存接口信息
     */
    @RequiresPermissions("his:api:edit")
    @Log(title = "接口信息", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(BizApi bizApi)
    {
        return toAjax(bizApiService.updateBizApi(bizApi));
    }

    /**
     * 删除接口信息
     */
    @RequiresPermissions("his:api:remove")
    @Log(title = "接口信息", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(bizApiService.deleteBizApiByApiIds(ids));
    }
}

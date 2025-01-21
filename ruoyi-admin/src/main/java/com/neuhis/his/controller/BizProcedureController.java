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
import com.neuhis.his.domain.entity.BizProcedure;
import com.neuhis.his.service.IBizProcedureService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 存储过程Controller
 * 
 * @author zhangbin
 * @date 2023-08-23
 */
@Controller
@RequestMapping("/his/procedure")
public class BizProcedureController extends BaseController
{
    private String prefix = "his/procedure";

    @Autowired
    private IBizProcedureService bizProcedureService;

    @RequiresPermissions("his:procedure:view")
    @GetMapping()
    public String procedure()
    {
        return prefix + "/procedure";
    }

    /**
     * 查询存储过程列表
     */
    @RequiresPermissions("his:procedure:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(BizProcedure bizProcedure)
    {
        startPage();
        List<BizProcedure> list = bizProcedureService.selectBizProcedureList(bizProcedure);
        return getDataTable(list);
    }

    /**
     * 导出存储过程列表
     */
    @RequiresPermissions("his:procedure:export")
    @Log(title = "存储过程", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(BizProcedure bizProcedure)
    {
        List<BizProcedure> list = bizProcedureService.selectBizProcedureList(bizProcedure);
        ExcelUtil<BizProcedure> util = new ExcelUtil<BizProcedure>(BizProcedure.class);
        return util.exportExcel(list, "存储过程数据");
    }

    /**
     * 新增存储过程
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存存储过程
     */
    @RequiresPermissions("his:procedure:add")
    @Log(title = "存储过程", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(BizProcedure bizProcedure)
    {
        return toAjax(bizProcedureService.insertBizProcedure(bizProcedure));
    }

    /**
     * 修改存储过程
     */
    @RequiresPermissions("his:procedure:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        BizProcedure bizProcedure = bizProcedureService.selectBizProcedureById(id);
        mmap.put("bizProcedure", bizProcedure);
        return prefix + "/edit";
    }

    /**
     * 修改保存存储过程
     */
    @RequiresPermissions("his:procedure:edit")
    @Log(title = "存储过程", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(BizProcedure bizProcedure)
    {
        return toAjax(bizProcedureService.updateBizProcedure(bizProcedure));
    }

    /**
     * 删除存储过程
     */
    @RequiresPermissions("his:procedure:remove")
    @Log(title = "存储过程", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(bizProcedureService.deleteBizProcedureByIds(ids));
    }

    /**
     * 执行存储过程（页面）
     */
    @RequiresPermissions("his:procedure:edit")
    @GetMapping("/run/{id}")
    public String run(@PathVariable("id") Long id, ModelMap mmap)
    {
        BizProcedure bizProcedure = bizProcedureService.selectBizProcedureById(id);
        mmap.put("bizProcedure", bizProcedure);
        return prefix + "/run";
    }

    /**
     * 执行存储过程
     */
    @RequiresPermissions("his:procedure:edit")
    @PostMapping("/run")
    @ResponseBody
    public AjaxResult runSave(BizProcedure bizProcedureParam)
    {
        String msg = bizProcedureService.runProcedureV2(bizProcedureParam);
        if(msg.indexOf("成功")>-1){
            return AjaxResult.success(msg);
        }else{
            return AjaxResult.warn(msg);
        }
    }
}

package com.ruoyi.web.controller.xnlmp;

import java.util.List;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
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
import com.ruoyi.xnlmp.domain.MpMembershipLevel;
import com.ruoyi.xnlmp.service.IMpMembershipLevelService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 会员等级Controller
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Api(tags = "会员等级")
@Controller
@RequestMapping("/xnlmp/level")
public class MpMembershipLevelController extends BaseController
{
    private String prefix = "xnlmp/level";

    @Autowired
    private IMpMembershipLevelService mpMembershipLevelService;

    @RequiresPermissions("xnlmp:level:view")
    @GetMapping()
    public String level()
    {
        return prefix + "/level";
    }

    /**
     * 查询会员等级列表
     */
    @RequiresPermissions("xnlmp:level:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpMembershipLevel mpMembershipLevel)
    {
        startPage();
        List<MpMembershipLevel> list = mpMembershipLevelService.selectMpMembershipLevelList(mpMembershipLevel);
        return getDataTable(list);
    }

    /**
     * 导出会员等级列表
     */
    @RequiresPermissions("xnlmp:level:export")
    @Log(title = "会员等级", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpMembershipLevel mpMembershipLevel)
    {
        List<MpMembershipLevel> list = mpMembershipLevelService.selectMpMembershipLevelList(mpMembershipLevel);
        ExcelUtil<MpMembershipLevel> util = new ExcelUtil<MpMembershipLevel>(MpMembershipLevel.class);
        return util.exportExcel(list, "会员等级数据");
    }

    /**
     * 新增会员等级
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存会员等级
     */
    @RequiresPermissions("xnlmp:level:add")
    @Log(title = "会员等级", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpMembershipLevel mpMembershipLevel)
    {
        return toAjax(mpMembershipLevelService.insertMpMembershipLevel(mpMembershipLevel));
    }

    /**
     * 修改会员等级
     */
    @RequiresPermissions("xnlmp:level:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MpMembershipLevel mpMembershipLevel = mpMembershipLevelService.selectMpMembershipLevelById(id);
        mmap.put("mpMembershipLevel", mpMembershipLevel);
        return prefix + "/edit";
    }

    /**
     * 修改保存会员等级
     */
    @RequiresPermissions("xnlmp:level:edit")
    @Log(title = "会员等级", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpMembershipLevel mpMembershipLevel)
    {
        return toAjax(mpMembershipLevelService.updateMpMembershipLevel(mpMembershipLevel));
    }

    /**
     * 删除会员等级
     */
    @RequiresPermissions("xnlmp:level:remove")
    @Log(title = "会员等级", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mpMembershipLevelService.deleteMpMembershipLevelByIds(ids));
    }

    @ApiOperation(value = "会员等级列表")
    @GetMapping("/mpList")
    @ResponseBody
    public TableDataInfo mpList()
    {
        startPage();
        List<MpMembershipLevel> list = mpMembershipLevelService.selectMpMembershipLevelList(null);
        return getDataTable(list);
    }
}

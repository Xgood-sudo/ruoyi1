package com.ruoyi.web.controller.xnlmp;

import java.util.List;

import com.ruoyi.xnlmp.domain.MpMembershipLevel;
import com.ruoyi.xnlmp.service.IMpMembershipLevelService;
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
import com.ruoyi.xnlmp.domain.MpMember;
import com.ruoyi.xnlmp.service.IMpMemberService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 会员Controller
 *
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/member")
public class MpMemberController extends BaseController {

    @Autowired
    private IMpMembershipLevelService mpMembershipLevelService;

    private String prefix = "xnlmp/member";

    @Autowired
    private IMpMemberService mpMemberService;

    @RequiresPermissions("xnlmp:member:view")
    @GetMapping()
    public String member(ModelMap mmap) {
        List<MpMembershipLevel> list = mpMembershipLevelService.selectMpMembershipLevelList(null);
        mmap.put("levels", list);
        return prefix + "/member";
    }

    /**
     * 查询会员列表
     */
    @RequiresPermissions("xnlmp:member:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpMember mpMember) {
        startPage();
        List<MpMember> list = mpMemberService.selectMpMemberList(mpMember);
        return getDataTable(list);
    }

    /**
     * 导出会员列表
     */
    @RequiresPermissions("xnlmp:member:export")
    @Log(title = "会员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpMember mpMember) {
        List<MpMember> list = mpMemberService.selectMpMemberList(mpMember);
        ExcelUtil<MpMember> util = new ExcelUtil<MpMember>(MpMember.class);
        return util.exportExcel(list, "会员数据");
    }

    /**
     * 新增会员
     */
    @GetMapping("/add")
    public String add(ModelMap mmap) {
        List<MpMembershipLevel> list = mpMembershipLevelService.selectMpMembershipLevelList(null);
        mmap.put("list", list);
        return prefix + "/add";
    }

    /**
     * 新增保存会员
     */
    @RequiresPermissions("xnlmp:member:add")
    @Log(title = "会员", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpMember mpMember) {
        MpMember member = new MpMember();
        member.setIdNumber(mpMember.getIdNumber());
        List<MpMember> mpMembers = mpMemberService.selectMpMemberList(member);
        if (mpMembers.size() > 0) {
            return AjaxResult.error("身份证号已存在！");
        }
        return toAjax(mpMemberService.insertMpMember(mpMember));
    }

    /**
     * 修改会员
     */
    @RequiresPermissions("xnlmp:member:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        List<MpMembershipLevel> list = mpMembershipLevelService.selectMpMembershipLevelList(null);
        MpMember mpMember = mpMemberService.selectMpMemberById(id);
        mmap.put("list", list);
        mmap.put("mpMember", mpMember);
        return prefix + "/edit";
    }

    /**
     * 修改保存会员
     */
    @RequiresPermissions("xnlmp:member:edit")
    @Log(title = "会员", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpMember mpMember) {
        return toAjax(mpMemberService.updateMpMember(mpMember));
    }

    /**
     * 删除会员
     */
    @RequiresPermissions("xnlmp:member:remove")
    @Log(title = "会员", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mpMemberService.deleteMpMemberByIds(ids));
    }
}

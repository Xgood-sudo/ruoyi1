package com.ruoyi.web.controller.ws;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysUserRole;
import com.ruoyi.system.domain.WsMngProject;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.IWsMngProjectService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 给排水项目Controller
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
@Controller
@RequestMapping("/ws/project")
public class WsMngProjectController extends BaseController
{
    private String prefix = "ws/project";

    @Autowired
    private IWsMngProjectService wsMngProjectService;

    @Autowired
    private ISysRoleService iSysRoleService;

    @Autowired
    private ISysUserService iSysUserService;

    @RequiresPermissions("ws:project:view")
    @GetMapping()
    public String project()
    {
        return prefix + "/project";
    }

    /**
     * 查询给排水项目列表
     */
    @RequiresPermissions("ws:project:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(WsMngProject wsMngProject)
    {
        startPage();
        //返回数据
        List<WsMngProject> list = new ArrayList<>();
        //获取当前登录用户
        SysUser currentUser = (SysUser) SecurityUtils.getSubject().getPrincipal();
        //获取用户信息
        Long userId = currentUser.getUserId();

        //查找出来当前用户的所有角色ID
        List<SysUserRole> rolesId = iSysUserService.selectUserRoleByUserId(userId);


        System.out.println("当前用户ID和用户类型ID：");
        System.out.println(userId+"   "+rolesId);

        while(rolesId.size()>0){
            SysUserRole sysUserRole = rolesId.get(0);
            String roleKey = iSysRoleService.selectRoleById(sysUserRole.getRoleId()).getRoleKey();

            System.out.println("当前用户是");
            System.out.println(userId + "   " + roleKey);

            if(roleKey.equals("普通员工")){
                System.out.println("普通员工");
                List<WsMngProject> temp = wsMngProjectService.selectWsMngProjectListByUserId(userId);
                if(temp.size()>0){
                    list.addAll(temp);
                }
            } else if(roleKey.equals("admin")){
                System.out.println("admin");
                List<WsMngProject> temp = wsMngProjectService.selectWsMngProjectList(wsMngProject);
                if(temp.size()>0){
                    list.addAll(temp);
                }else{
                    System.out.println("没有数据");
                }
            } else if (roleKey.equals("质检工程师")) {
                System.out.println("质检工程师");
                List<WsMngProject> temp = wsMngProjectService.selectWsMngProjectListByInspectorId(userId);
                if(temp.size()>0){
                    list.addAll(temp);
                }else{
                    System.out.println("没有数据");
                }
            }else{
                System.out.println("没有身份？");
                List<WsMngProject> temp = wsMngProjectService.selectWsMngProjectList(wsMngProject);
                if(temp.size()>0){
                    list.addAll(temp);
                }else{
                    System.out.println("没有数据");
                }
            }

            rolesId.remove(0);
        }

        //去除重复数据
        final boolean sta = null != list && list.size() > 0;
        List returnList= new ArrayList();
        if (sta) {
            Set set = new HashSet();
            set.addAll(list);
            returnList.addAll(set);
        }
        return getDataTable(returnList);
    }

    /**
     * 导出给排水项目列表
     */
    @RequiresPermissions("ws:project:export")
    @Log(title = "给排水项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(WsMngProject wsMngProject)
    {
        List<WsMngProject> list = wsMngProjectService.selectWsMngProjectList(wsMngProject);
        ExcelUtil<WsMngProject> util = new ExcelUtil<WsMngProject>(WsMngProject.class);
        return util.exportExcel(list, "给排水项目数据");
    }

    /**
     * 新增给排水项目
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存给排水项目
     */
    @RequiresPermissions("ws:project:add")
    @Log(title = "给排水项目", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(WsMngProject wsMngProject)
    {
        return toAjax(wsMngProjectService.insertWsMngProject(wsMngProject));
    }

    /**
     * 修改给排水项目
     */
    @RequiresPermissions("ws:project:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        WsMngProject wsMngProject = wsMngProjectService.selectWsMngProjectById(id);
        mmap.put("wsMngProject", wsMngProject);
        return prefix + "/edit";
    }

    /**
     * 修改保存给排水项目
     */
    @RequiresPermissions("ws:project:edit")
    @Log(title = "给排水项目", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(WsMngProject wsMngProject)
    {
        return toAjax(wsMngProjectService.updateWsMngProject(wsMngProject));
    }

    /**
     * 删除给排水项目
     */
    @RequiresPermissions("ws:project:remove")
    @Log(title = "给排水项目", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(wsMngProjectService.deleteWsMngProjectByIds(ids));
    }
}

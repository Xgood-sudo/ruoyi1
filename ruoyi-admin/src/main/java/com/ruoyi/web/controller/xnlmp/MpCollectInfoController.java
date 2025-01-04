package com.ruoyi.web.controller.xnlmp;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.framework.web.domain.server.Sys;
import com.ruoyi.web.constant.XnlMpConstant;
import com.ruoyi.xnlmp.domain.vo.MpCollectInfoVO;
import com.ruoyi.xnlmp.service.IMpColumnContentService;
import com.ruoyi.xnlmp.service.IMpProductInfoService;
import com.ruoyi.xnlmp.service.IMpSpecialistInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.xnlmp.domain.MpCollectInfo;
import com.ruoyi.xnlmp.service.IMpCollectInfoService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 收藏信息Controller
 *
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@RequestMapping("/xnlmp/collectInfo")
@Api(tags = "收藏")
public class MpCollectInfoController extends BaseController {
    private String prefix = "xnlmp/collectInfo";

    @Autowired
    private IMpCollectInfoService mpCollectInfoService;
    @Autowired
    private IMpProductInfoService mpProductInfoServiceImpl;
    @Autowired
    private IMpSpecialistInfoService specialistInfoServiceImpl;
    @Autowired
    private IMpColumnContentService columnContentServiceImpl;



    @RequiresPermissions("xnlmp:collectInfo:view")
    @GetMapping()
    public String info() {
        return prefix + "/info";
    }



    /**
     * 导出收藏信息列表
     */
    @RequiresPermissions("xnlmp:collectInfo:export")
    @Log(title = "收藏信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpCollectInfo mpCollectInfo) {
        List<MpCollectInfo> list = mpCollectInfoService.selectMpCollectInfoList(mpCollectInfo);
        ExcelUtil<MpCollectInfo> util = new ExcelUtil<MpCollectInfo>(MpCollectInfo.class);
        return util.exportExcel(list, "收藏信息数据");
    }

    /**
     * 新增收藏信息
     */
    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }



    /**
     * 修改收藏信息
     */
    @RequiresPermissions("xnlmp:collectInfo:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        MpCollectInfo mpCollectInfo = mpCollectInfoService.selectMpCollectInfoById(id);
        mmap.put("mpCollectInfo", mpCollectInfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存收藏信息
     */
    @RequiresPermissions("xnlmp:collectInfo:edit")
    @Log(title = "收藏信息", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpCollectInfo mpCollectInfo) {
        return toAjax(mpCollectInfoService.updateMpCollectInfo(mpCollectInfo));
    }

    @Log(title = "收藏信息", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    @ApiOperation("取消收藏")
    public AjaxResult remove(@RequestBody MpCollectInfo mpCollectInfo) {
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        mpCollectInfo.setUserId(principal.getUserId());
        return toAjax(mpCollectInfoService.deleteMpCollectInfo(mpCollectInfo));
    }

    /**
     * 查询收藏信息列表
     */
    @PostMapping("/list")
    @ResponseBody
    @ApiOperation(value = "我的收藏列表")
    public TableDataInfo list(@RequestBody MpCollectInfo mpCollectInfo) {
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        mpCollectInfo.setUserId(principal.getUserId());
        startPage();
        List<MpCollectInfo> list = mpCollectInfoService.selectMpCollectInfoList(mpCollectInfo);
        List<MpCollectInfoVO> mpCollectInfoVOS = new ArrayList<>();
        list.forEach(x->{
            MpCollectInfoVO vo = new MpCollectInfoVO();
            BeanUtils.copyProperties(x,vo);
            Long type = x.getType();
            String str = "";
            if (XnlMpConstant.COLLECT_TYPE_PRODUCT.equals(type)){
                str = mpProductInfoServiceImpl.selectMpProductInfoById(vo.getItemId()).getName();
            }else if(XnlMpConstant.COLLECT_TYPE_SPECIALIST.equals(type)){
                str = specialistInfoServiceImpl.selectMpSpecialistInfoById(vo.getItemId()).getName();
            }else if(XnlMpConstant.COLLECT_TYPE_CONTENT.equals(type)){
                str = columnContentServiceImpl.selectMpColumnContentById(vo.getItemId()).getTitle();
            }else {
                str = "未知";
            }
            vo.setItemName(str);
            mpCollectInfoVOS.add(vo);
        });
        return getDataTable(mpCollectInfoVOS);
    }

    /**
     * 新增保存收藏信息
     */
    @Log(title = "收藏信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    @ApiOperation("添加收藏")
    public AjaxResult addSave(@RequestBody MpCollectInfo mpCollectInfo) {
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        mpCollectInfo.setUserId(principal.getUserId());
        return toAjax(mpCollectInfoService.insertMpCollectInfo(mpCollectInfo));
    }

    @PostMapping("/isCollect")
    @ResponseBody
    @ApiOperation(value = "判断是否已收藏")
    public AjaxResult isCollect(@RequestBody MpCollectInfo mpCollectInfo) {
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        mpCollectInfo.setUserId(principal.getUserId());
        List<MpCollectInfo> list = mpCollectInfoService.selectMpCollectInfoList(mpCollectInfo);
        return success(list.size() > 0 ? true : false);
    }
}

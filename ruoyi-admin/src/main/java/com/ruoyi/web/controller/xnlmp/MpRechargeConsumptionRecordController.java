package com.ruoyi.web.controller.xnlmp;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.web.constant.XnlMpConstant;
import com.ruoyi.xnlmp.domain.MpProductInfo;
import com.ruoyi.xnlmp.domain.vo.MpRechargeConsumptionRecordVO;
import com.ruoyi.xnlmp.service.IMpProductInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.BeanUtils;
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
@Api(tags = "消费记录")
@RequestMapping("/xnlmp/record")
public class MpRechargeConsumptionRecordController extends BaseController {
    private String prefix = "xnlmp/record";

    @Autowired
    private IMpRechargeConsumptionRecordService mpRechargeConsumptionRecordService;
    @Autowired
    private ISysUserService userService;

    @Autowired
    private IMpProductInfoService  mpProductInfoServiceImpl;


    @RequiresPermissions("xnlmp:record:view")
    @GetMapping()
    public String record() {
        return prefix + "/record";
    }

    /**
     * 查询充值、消费记录列表
     */
    @RequiresPermissions("xnlmp:record:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MpRechargeConsumptionRecord mpRechargeConsumptionRecord) {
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
    public AjaxResult export(MpRechargeConsumptionRecord mpRechargeConsumptionRecord) {
        List<MpRechargeConsumptionRecord> list = mpRechargeConsumptionRecordService.selectMpRechargeConsumptionRecordList(mpRechargeConsumptionRecord);
        ExcelUtil<MpRechargeConsumptionRecord> util = new ExcelUtil<MpRechargeConsumptionRecord>(MpRechargeConsumptionRecord.class);
        return util.exportExcel(list, "充值、消费记录数据");
    }

    /**
     * 新增充值、消费记录
     */
    @GetMapping("/add")
    public String add(ModelMap mmap) {
        SysUser user = new SysUser();
        user.setUserType(XnlMpConstant.USER_TYPE_MEMBER);
        List<SysUser> userList = userService.selectUserList(user);
        List<SysUser> collect = userList.stream().filter(x -> Objects.nonNull(x.getRealName())).collect(Collectors.toList());
        mmap.put("userList",collect);
        return prefix + "/add";
    }

    /**
     * 新增保存充值、消费记录
     */
    @RequiresPermissions("xnlmp:record:add")
    @Log(title = "充值、消费记录", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpRechargeConsumptionRecord mpRechargeConsumptionRecord) {
        return toAjax(mpRechargeConsumptionRecordService.insertMpRechargeConsumptionRecord(mpRechargeConsumptionRecord));
    }

    /**
     * 修改充值、消费记录
     */
    @RequiresPermissions("xnlmp:record:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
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
    public AjaxResult editSave(MpRechargeConsumptionRecord mpRechargeConsumptionRecord) {
        return toAjax(mpRechargeConsumptionRecordService.updateMpRechargeConsumptionRecord(mpRechargeConsumptionRecord));
    }

    /**
     * 删除充值、消费记录
     */
    @RequiresPermissions("xnlmp:record:remove")
    @Log(title = "充值、消费记录", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mpRechargeConsumptionRecordService.deleteMpRechargeConsumptionRecordByIds(ids));
    }

    /**
     * 查询充值、消费记录列表
     */
    @GetMapping("/mpList")
    @ApiOperation("我的消费记录")
    @ResponseBody
    public TableDataInfo mpList() {
        MpRechargeConsumptionRecord mpRechargeConsumptionRecord  = new MpRechargeConsumptionRecord();
        Subject subject = SecurityUtils.getSubject();
        SysUser principal = (SysUser) subject.getPrincipal();
        mpRechargeConsumptionRecord.setUserId(principal.getUserId());
        startPage();
        List<MpRechargeConsumptionRecord> list = mpRechargeConsumptionRecordService.selectMpRechargeConsumptionRecordList(mpRechargeConsumptionRecord);
        List< MpRechargeConsumptionRecordVO> vos = new ArrayList<>();
        list.forEach(x -> {
            MpRechargeConsumptionRecordVO vo = new MpRechargeConsumptionRecordVO();
            BeanUtils.copyProperties(x,vo);

            if(XnlMpConstant.RECORD_TYPE_RECHARGE.intValue() == x.getType().intValue()) {
                vo.setProductInfoName("会员充值");
            }else {
                MpProductInfo mpProductInfo = mpProductInfoServiceImpl.selectMpProductInfoById(x.getProductInfoId());
                vo.setProductInfoName(mpProductInfo.getName());
            }
            vos.add(vo);
        });
        return getDataTable(vos);
    }
}

package com.ruoyi.web.controller.xnlmp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.system.service.ISysDictTypeService;
import com.ruoyi.xnlmp.domain.MpSepcialistLabel;
import com.ruoyi.xnlmp.domain.vo.MpSpecialistInfoVO;
import com.ruoyi.xnlmp.service.IMpSepcialistLabelService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.xnlmp.domain.MpSpecialistInfo;
import com.ruoyi.xnlmp.service.IMpSpecialistInfoService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 专家信息Controller
 *
 * @author ruoyi
 * @date 2024-12-14
 */
@Controller
@Api(tags = "专家信息")
@RequestMapping("/xnlmp/specialistInfo")
public class MpSpecialistInfoController extends BaseController {
    private String prefix = "xnlmp/specialistInfo";

    @Autowired
    private IMpSpecialistInfoService mpSpecialistInfoService;

    @Autowired
    private IMpSepcialistLabelService mpSepcialistLabelServiceImpl;

    @Autowired
    private DictService dictServiceImpl;


    @RequiresPermissions("xnlmp:specialistInfo:view")
    @GetMapping()
    public String info() {
        return prefix + "/info";
    }

    /**
     * 查询专家信息列表
     */
    @PostMapping("/list")
    @RequiresPermissions("xnlmp:specialistInfo:list")
    @ResponseBody
    public TableDataInfo list(MpSpecialistInfo mpSpecialistInfo) {
        startPage();
        List<MpSpecialistInfo> list = mpSpecialistInfoService.selectMpSpecialistInfoList(mpSpecialistInfo);
        return getDataTable(list);
    }

    /**
     * 导出专家信息列表
     */
    @RequiresPermissions("xnlmp:specialistInfo:export")
    @Log(title = "专家信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MpSpecialistInfo mpSpecialistInfo) {
        List<MpSpecialistInfo> list = mpSpecialistInfoService.selectMpSpecialistInfoList(mpSpecialistInfo);
        ExcelUtil<MpSpecialistInfo> util = new ExcelUtil<MpSpecialistInfo>(MpSpecialistInfo.class);
        return util.exportExcel(list, "专家信息数据");
    }

    /**
     * 新增专家信息
     */
    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }

    /**
     * 新增保存专家信息
     */
    @RequiresPermissions("xnlmp:specialistInfo:add")
    @Log(title = "专家信息", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MpSpecialistInfo mpSpecialistInfo) {
        return toAjax(mpSpecialistInfoService.insertMpSpecialistInfo(mpSpecialistInfo));
    }

    /**
     * 修改专家信息
     */
    @RequiresPermissions("xnlmp:specialistInfo:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        // 根据ID获取专家信息
        MpSpecialistInfo mpSpecialistInfo = mpSpecialistInfoService.selectMpSpecialistInfoById(id);

        // 创建用于查询专家标签的条件对象
        MpSepcialistLabel mpSpecialistLabel = new MpSepcialistLabel();
        mpSpecialistLabel.setSepcialistInfoId(id);
        // 查询该专家对应的所有标签列表
        List<MpSepcialistLabel> mpSpecialistLabels = mpSepcialistLabelServiceImpl.selectMpSepcialistLabelList(mpSpecialistLabel);
        // 处理mpSpecialistLabels可能为null的情况，若为null则赋值为空列表
        if (mpSpecialistLabels == null) {
            mpSpecialistLabels = new ArrayList<>();
        }

        // 将标签列表中的标签ID提取出来放入模型，方便后续在视图中使用（用于select标签回显选中）
        List<String> specialistLabelIds = mpSpecialistLabels.stream()
                .map(MpSepcialistLabel::getSepcialistLabelId)
                .collect(Collectors.toList());

        // 获取所有用于展示的标签数据（字典数据）
        List<SysDictData> labels = dictServiceImpl.getType("mp_specialist_label");
        // 处理labels可能为null的情况，若为null则赋值为空列表
        if (labels == null) {
            labels = new ArrayList<>();
        }

        mmap.put("mpSpecialistLabels", specialistLabelIds);
        mmap.put("mpSpecialistInfo", mpSpecialistInfo);
        mmap.put("labels", labels);
        return prefix + "/edit";
    }

    /**
     * 修改保存专家信息
     */
    @RequiresPermissions("xnlmp:specialistInfo:edit")
    @Log(title = "专家信息", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MpSpecialistInfo mpSpecialistInfo) {
        return toAjax(mpSpecialistInfoService.updateMpSpecialistInfo(mpSpecialistInfo));
    }

    /**
     * 删除专家信息
     */
    @RequiresPermissions("xnlmp:specialistInfo:remove")
    @Log(title = "专家信息", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mpSpecialistInfoService.deleteMpSpecialistInfoByIds(ids));
    }


    @PostMapping("/mpList")
    @ResponseBody
    @ApiOperation(value = "专家列表")
    public TableDataInfo mpList(@RequestBody MpSpecialistInfo mpSpecialistInfo) {
        startPage();
        List<MpSpecialistInfo> list = mpSpecialistInfoService.selectMpSpecialistInfoList(mpSpecialistInfo);
        List<MpSpecialistInfoVO> mpSpecialistInfoVOList = new ArrayList<>();
        list.forEach(x -> {
            MpSpecialistInfoVO mpSpecialistInfoVO = getMpSpecialistInfoVO(x);
            mpSpecialistInfoVOList.add(mpSpecialistInfoVO);
        });
        return getDataTable(mpSpecialistInfoVOList);
    }




    @GetMapping("/details/{id}")
    @ResponseBody
    @ApiOperation(value = "专家详情")
    public AjaxResult details(@PathVariable("id") Long id) {
        // 根据ID获取专家信息
        MpSpecialistInfo mpSpecialistInfo = mpSpecialistInfoService.selectMpSpecialistInfoById(id);
        MpSpecialistInfoVO mpSpecialistInfoVO = getMpSpecialistInfoVO(mpSpecialistInfo);
        return success(mpSpecialistInfoVO);
    }

    private MpSpecialistInfoVO getMpSpecialistInfoVO(MpSpecialistInfo x) {
        String mpSpecialistPost = dictServiceImpl.getLabel("mp_specialist_post", x.getPosition().toString());
        MpSpecialistInfoVO mpSpecialistInfoVO = new MpSpecialistInfoVO();
        BeanUtils.copyProperties(x,mpSpecialistInfoVO);
        String[] split = x.getTag().split(",");
        List<String> listVO = new ArrayList<>();
        for (String s : split) {
            listVO.add(dictServiceImpl.getLabel("mp_specialist_label", s));
        }
        mpSpecialistInfoVO.setTag(listVO);
        mpSpecialistInfoVO.setPosition(mpSpecialistPost);
        return mpSpecialistInfoVO;
    }
}

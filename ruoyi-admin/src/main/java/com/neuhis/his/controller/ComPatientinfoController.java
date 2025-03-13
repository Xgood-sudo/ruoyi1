package com.neuhis.his.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.domain.entity.his.ComPatientinfo;
import com.neuhis.his.service.his.IComPatientinfoService;
import com.neuhis.utils.IdcardUtil;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 存储过程Controller
 * 
 * @author zhangbin
 * @date 2023-08-23
 */
@Controller
@RequestMapping("/his/comPatientinfo")
public class ComPatientinfoController extends BaseController
{
    private String prefix = "his/comPatientinfo";

    @Autowired
    private IComPatientinfoService IComPatientinfoService;

    @GetMapping()
    public String procedure()
    {
        return prefix + "/list";
    }

    /**
     * 列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(ComPatientinfo comPatientinfo)
    {
//        if(StringUtils.isBlank(comPatientinfo.getCardNo())&&StringUtils.isBlank(comPatientinfo.getIdenno())&&StringUtils.isBlank(comPatientinfo.getName())){
//            comPatientinfo.setCardNo("neusoft");
//        }
        List<ComPatientinfo> list = IComPatientinfoService.selectListLimit10(comPatientinfo);
//        list.forEach(obj->{
//                    if(!IdcardUtil.isValidCard(obj.getIdenno())){
//                        System.out.println("身份证号校验未通过："+obj.getIdenno());
//                    }
//        });
        return getDataTable(list);
    }


    /**
     * 修改
     */
    @RequiresPermissions("his:procedure:edit")
    @GetMapping("/edit/{cardNo}")
    public String edit(@PathVariable("cardNo") String cardNo, ModelMap mmap)
    {
        ComPatientinfo comPatientinfo = IComPatientinfoService.selectByPrimaryKey(cardNo);
        mmap.put("comPatientinfo", comPatientinfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(ComPatientinfo comPatientinfoParam)
    {
        ComPatientinfo comPatientinfo = new ComPatientinfo();
        if(StringUtils.isNotBlank(comPatientinfoParam.getCardNo())){
            comPatientinfo.setCardNo(comPatientinfoParam.getCardNo());
        }else{
            return AjaxResult.warn("就诊卡号不能为空");
        }
        if(StringUtils.isNotBlank(comPatientinfoParam.getIdenno())){
            if(IdcardUtil.isValidCard(comPatientinfoParam.getIdenno())){
                comPatientinfo.setIdenno(comPatientinfoParam.getIdenno());
                comPatientinfo.setSexCode(IdcardUtil.getSexMF(comPatientinfoParam.getIdenno()));
            }else{
//                return AjaxResult.warn("身份证号校验未通过");
            }
        }
        if(StringUtils.isNotBlank(comPatientinfoParam.getHomeTel())){
            comPatientinfo.setHomeTel(comPatientinfoParam.getHomeTel());
        }
        return toAjax(IComPatientinfoService.updateByPrimaryKeySelective(comPatientinfo));
    }

    /**
     * 更新性别
     */
    @PostMapping("/updateSex")
    @ResponseBody
    public AjaxResult updateSex(ComPatientinfo comPatientinfoParam)
    {
        ComPatientinfo comPatientinfo = new ComPatientinfo();
        if(StringUtils.isNotBlank(comPatientinfoParam.getCardNo())){
            comPatientinfo.setCardNo(comPatientinfoParam.getCardNo());
        }else{
            return AjaxResult.warn("就诊卡号不能为空");
        }
        if(StringUtils.isNotBlank(comPatientinfoParam.getIdenno())){
            if(IdcardUtil.isValidCard(comPatientinfoParam.getIdenno())){
                comPatientinfo.setIdenno(comPatientinfoParam.getIdenno());
                comPatientinfo.setSexCode(IdcardUtil.getSexMF(comPatientinfoParam.getIdenno()));
            }else{
                return AjaxResult.warn("身份证号校验未通过");
            }
        }else{
            return AjaxResult.warn("身份证号不能为空");
        }
        return toAjax(IComPatientinfoService.updateSex(comPatientinfo));
    }
}

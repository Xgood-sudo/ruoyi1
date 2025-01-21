package com.neuhis.his.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.domain.entity.ComEmployee;
import com.neuhis.his.domain.entity.ComPatientinfo;
import com.neuhis.his.service.IComEmployeeService;
import com.neuhis.his.service.IComPatientinfoService;
import com.neuhis.utils.IdcardUtil;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/his/comEmployee")
public class ComEmployeeController extends BaseController {

    private String prefix = "his/comEmployee";

    @Autowired
    private IComEmployeeService comEmployeeService;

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
    public TableDataInfo list(ComEmployee record)
    {
        List<ComEmployee> list = comEmployeeService.selectList(record);
        return getDataTable(list);
    }


    /**
     * 修改
     */
    @RequiresPermissions("his:procedure:edit")
    @GetMapping("/edit/{emplCode}")
    public String edit(@PathVariable("emplCode") String emplCode, ModelMap mmap)
    {
        ComEmployee comEmployee = comEmployeeService.selectByPrimaryKey(emplCode);
        mmap.put("comEmployee", comEmployee);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(ComEmployee record)
    {
        ComEmployee comEmployee = new ComEmployee();
        if(StringUtils.isNotBlank(record.getEmplCode())){
            comEmployee.setEmplCode(record.getEmplCode());
        }else{
            return AjaxResult.warn("员工代码不能为空");
        }
        if(StringUtils.isNotBlank(record.getIdenno())){
            if(IdcardUtil.isValidCard(record.getIdenno())){
                comEmployee.setIdenno(record.getIdenno());
                comEmployee.setSexCode(IdcardUtil.getSexMF(record.getIdenno()));
            }else{
//                return AjaxResult.warn("身份证号校验未通过");
            }
        }
        if(StringUtils.isNotBlank(record.getRelationTel())){
            comEmployee.setRelationTel(record.getRelationTel());
        }
        return toAjax(comEmployeeService.updateByPrimaryKeySelective(comEmployee));
    }
}

package com.neuhis.his.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONUtil;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.domain.entity.*;
import com.neuhis.his.mapper.ComPatientinfoMapper;
import com.neuhis.his.mapper.FinIprInmaininfoMapper;
import com.neuhis.his.mapper.MetMrsBaseMapper;
import com.neuhis.his.service.IBizHandleRecordService;
import com.neuhis.his.service.IComPatientinfoMixService;
import com.neuhis.his.service.IComPatientinfoService;
import com.neuhis.utils.IdcardUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;

@Service
public class ComPatientinfoMixServiceImpl implements IComPatientinfoMixService {

    @Autowired
    private IBizHandleRecordService bizHandleRecordService;

    @Autowired
    private IComPatientinfoService comPatientinfoService;

    @Override
    public boolean updateSexComPatientinfo(){
        BizHandleRecord bizHandleRecordParam = new BizHandleRecord();
        bizHandleRecordParam.setHandleType("updateSexComPatientinfo");
        bizHandleRecordParam.setHandleStatus(0);
        List<BizHandleRecord> allRecordByType = bizHandleRecordService.getAllRecordByType(bizHandleRecordParam);
        allRecordByType.stream().sorted(Comparator.comparing(BizHandleRecord::getHandleDate)).forEach(obj->{
            ComPatientinfo comPatientinfoParam = new ComPatientinfo();
            comPatientinfoParam.setOperDate(obj.getHandleDate());
            comPatientinfoParam.setSearchEntity(new SearchEntity());
            comPatientinfoParam.getSearchEntity().setStartTime(DateUtil.beginOfDay(obj.getHandleDate()));
            comPatientinfoParam.getSearchEntity().setEndTime(DateUtil.endOfDay(obj.getHandleDate()));
            List<ComPatientinfo> comPatientinfos = comPatientinfoService.selectList(comPatientinfoParam);
            comPatientinfos.forEach(obj2->{
                if(StringUtils.isNotBlank(obj2.getIdenno())){
                    if(IdcardUtil.isValidCard(obj2.getIdenno())){
                        String sexCode=IdcardUtil.getSexMF(obj2.getIdenno());
                        if(!sexCode.equals(obj2.getSexCode())){
                            ComPatientinfo comPatientinfo = new ComPatientinfo();
                            comPatientinfo.setCardNo(obj2.getCardNo());
                            comPatientinfo.setSexCode(sexCode);
                            System.out.println("===========性别错误========================================================="+JSONUtil.toJsonStr(comPatientinfo));
                            comPatientinfoService.updateByPrimaryKeySelective(comPatientinfo);
                        }
                    }
                }
            });
            //更新任务记录表
            obj.setHandleStatus(1);
            obj.setHandleMsg("处理完成");
            obj.setUpdateTime(DateUtil.date());
            bizHandleRecordService.updateBizHandleRecord(obj);
        });
        return true;
    }

}

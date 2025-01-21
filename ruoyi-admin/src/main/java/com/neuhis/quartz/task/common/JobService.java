package com.neuhis.quartz.task.common;

import cn.hutool.core.date.DateUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.neuhis.his.domain.entity.BizJobSwitch;
import com.neuhis.his.service.IBizJobSwitchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class JobService {

    @Autowired
    IBizJobSwitchService bizJobSwitchService;

    private List<BizJobSwitch> bizJobSwitches = null;

    private Date refreshTime=new Date();

    public boolean isEnable(String switchCode) {
        String activeProfile = SpringUtil.getActiveProfile();
        if (bizJobSwitches == null) {
            bizJobSwitches = bizJobSwitchService.selectBizJobSwitchList(new BizJobSwitch());
            //设置15分钟后刷新
            refreshTime= DateUtil.offsetMinute(DateUtil.date(),15);
        }
        if (DateUtil.date().after(refreshTime)) {
            bizJobSwitches = bizJobSwitchService.selectBizJobSwitchList(new BizJobSwitch());
            refreshTime= DateUtil.date();
        }
        if (bizJobSwitches != null && bizJobSwitches.size() > 0) {
            for (BizJobSwitch bizJobSwitch : bizJobSwitches) {
                if (switchCode.equals(bizJobSwitch.getSwitchCode())) {
                    if (bizJobSwitch.getEnable() && activeProfile.equals(bizJobSwitch.getEvn())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

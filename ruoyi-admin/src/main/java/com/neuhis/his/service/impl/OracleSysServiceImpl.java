package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.dto.DeadLock;
import com.neuhis.his.mapper.MetMrsBaseMapper;
import com.neuhis.his.mapper.OracleSysMapper;
import com.neuhis.his.service.IOracleSysService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
public class OracleSysServiceImpl implements IOracleSysService {

    @Resource
    private OracleSysMapper oracleSysMapper;

    @Override
    public List<DeadLock> getDeadLockSession() {
        return oracleSysMapper.getDeadLockSession();
    }

    @Override
    public void killSession(String sessionStr) {
        try {
            oracleSysMapper.killSession(sessionStr);
        }catch (Exception e){
            System.out.println("数据库啥死锁异常："+e.getMessage());
        }
    }
}

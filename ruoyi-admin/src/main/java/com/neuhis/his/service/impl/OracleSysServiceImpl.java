package com.neuhis.his.service.impl;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.collection.ListUtil;
import com.fasterxml.jackson.databind.ser.Serializers;
import com.neuhis.his.domain.dto.DeadLockRac;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.dto.DeadLock;
import com.neuhis.his.mapper.OracleSysMapper;
import com.neuhis.his.service.IOracleSysService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service(value = "oracleSysService_his")
@DataSource(value = DataSourceType.SLAVE)
public class OracleSysServiceImpl implements IOracleSysService {
    @Resource
    private OracleSysMapper oracleSysMapper;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<DeadLock> getDeadLockSessionV1() {
        return oracleSysMapper.getDeadLockSessionV1();
    }

    @Override
    public List<DeadLockRac> getDeadLockSessionV2Rac() {
        List<DeadLockRac> deadLockRacs = oracleSysMapper.getDeadLockSessionV2Rac();
        /*deadLockRacs.add(new DeadLockRac(1, "根锁为此会话杀我KILL ME or igore", "001"));
        deadLockRacs.add(new DeadLockRac(5728, "<根锁会话>4903 【SID=4903】的SQL阻塞了本语句[5728]杀掉他", "5728"));
        deadLockRacs.add(new DeadLockRac(2222, "<根锁会话>1111 【SID=1111】的SQL阻塞了本语句[2222]杀掉他", "5728"));
        deadLockRacs.add(new DeadLockRac(3333, "<根锁会话>1 【SID=1】的SQL阻塞了本语句[3333]杀掉他", "5728"));*/
        return this.findV2DeadLockRacSessionId(deadLockRacs);
    }

    @Override
    public List<DeadLock> getDeadLockSessionV3Slow() {
        return oracleSysMapper.getDeadLockSessionV3Slow();
    }

    @Override
    public void killSession(String sessionStr) {
        try {
            if (StringUtils.isNotEmpty(sessionStr)) {
                log.info("查杀进程id:" + sessionStr);
                oracleSysMapper.killSession(sessionStr);
            }
        }catch (Exception e){
            log.error("数据库杀死锁异常："+e.getMessage());
        }
    }

    private List<DeadLockRac> findV2DeadLockRacSessionId(List<DeadLockRac> deadLockRacs) {
        //找到有问题的进程
        DeadLockRac problematicSession = DeadlockResolver.findProblematicSession(deadLockRacs);
        if (problematicSession != null) {
            return ListUtil.of(problematicSession);
        }
        return Lists.newArrayList();
    }
}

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
@Service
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

    //进程列表：本进程号SID、阻塞id 三列
    //1、“阻塞id”有四种情况，先找：“的SQL阻塞了本语句”的取得：“【SID=”的取值
    //2、找到：“本进程号SID” = “【SID=”的一行，如果本行：“阻塞id”是 情况3，结束，否则继续递归。
    private static class DeadlockResolver {
        public static final String BLOCK_FIND_TXT = "的SQL阻塞了本语句";
        public static final String BLOCK_ROOT_TXT = "根锁为此会话杀我KILL ME or igore";
        public static DeadLockRac findProblematicSession(List<DeadLockRac> deadlockList) {
            Map<Integer, DeadLockRac> sidMap = new HashMap<>();

            // First pass: build a map for quick lookup by SID
            for (DeadLockRac deadlock : deadlockList) {
                sidMap.put(deadlock.get本进程号SID(), deadlock);
            }

            // Second pass: look for entries that match the criteria
            for (DeadLockRac deadlock : deadlockList) {
                if (deadlock.get阻塞SID().contains(BLOCK_FIND_TXT)) {
                    // Extract the blocking SID
                    int blockingSID = extractBlockingSID(deadlock.get阻塞SID());
                    DeadLockRac blockingSession = sidMap.get(blockingSID);

                    // Check if the blocking session's 阻塞SID is of case 3
                    while (blockingSession != null && !isRootBlock(blockingSession.get阻塞SID())) {
                        // If not case 3, recursively check the blocker of this session
                        String sqlText = blockingSession.get阻塞SID();
                        if (sqlText.contains(BLOCK_FIND_TXT)) {
                            blockingSID = extractBlockingSID(sqlText);
                            blockingSession = sidMap.get(blockingSID);
                        } else {
                            break; // Exit loop if it doesn't match case 4 anymore
                        }
                    }
                    if (blockingSession != null && isRootBlock(blockingSession.get阻塞SID())) {
                        return blockingSession; // Found problematic session
                    }
                }
            }
            return null; // No problematic session found
        }

        private static boolean isRootBlock(String sqlText) {
            return sqlText.contains(BLOCK_ROOT_TXT);
        }

        private static int extractBlockingSID(String sqlText) {
            // Assuming format is like "...【SID=4903】..."
            String sidStr = sqlText.substring(sqlText.indexOf("【SID=") + 5, sqlText.indexOf("】"));
            return Integer.parseInt(sidStr.trim());
        }
    }
}

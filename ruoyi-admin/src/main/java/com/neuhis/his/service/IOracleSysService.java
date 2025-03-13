package com.neuhis.his.service;

import com.neuhis.his.domain.dto.DeadLock;
import com.neuhis.his.domain.dto.DeadLockRac;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface IOracleSysService {

    /**
     * 简易版查询，速度很快
     */
    List<DeadLock> getDeadLockSessionV1();
    /**
     * RAC版本，速度很快
     */
    List<DeadLockRac> getDeadLockSessionV2Rac();
    /**
     * slow版本
     */
    List<DeadLock> getDeadLockSessionV3Slow();
    /**
     * 杀进程
     */
    void killSession(String sessionStr);

    //进程列表：本进程号SID、阻塞id 三列
    //1、“阻塞id”有四种情况，先找：“的SQL阻塞了本语句”的取得：“【SID=”的取值
    //2、找到：“本进程号SID” = “【SID=”的一行，如果本行：“阻塞id”是 情况3，结束，否则继续递归。
    class DeadlockResolver {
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

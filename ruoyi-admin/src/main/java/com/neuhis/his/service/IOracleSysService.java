package com.neuhis.his.service;

import com.neuhis.his.domain.dto.DeadLock;
import com.neuhis.his.domain.dto.DeadLockRac;

import java.util.List;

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
}

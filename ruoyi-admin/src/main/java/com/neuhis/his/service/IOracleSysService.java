package com.neuhis.his.service;

import com.neuhis.his.domain.dto.DeadLock;

import java.util.List;

public interface IOracleSysService {

    List<DeadLock> getDeadLockSession();

    void killSession(String sessionStr);
}

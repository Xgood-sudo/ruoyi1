package com.neuhis.his.mapper;

import com.neuhis.his.domain.dto.DeadLock;
import com.neuhis.his.domain.entity.MetMrsBase;

import java.util.List;

public interface OracleSysMapper {

    List<DeadLock> getDeadLockSession();

    void killSession(String sessionStr);

}
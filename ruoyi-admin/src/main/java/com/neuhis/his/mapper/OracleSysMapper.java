package com.neuhis.his.mapper;

import com.neuhis.his.domain.dto.DeadLock;
import com.neuhis.his.domain.dto.DeadLockRac;

import java.util.List;

public interface OracleSysMapper {

    /**
     * 简版: 获取死锁进程
     * 主要用途是识别出那些已经处于等待锁状态超过5分钟并且当前是活跃的数据库会话,
     * 这对于诊断和解决数据库死锁或长时间运行的事务问题非常有用
     */
    List<DeadLock> getDeadLockSessionV1();

    /**
     * RAC方式，获取死锁对象
     * --查询跟踪卡顿的阻塞锁会话进程SQL（集群RAC）,速度很快
     * --解释：从 RAC（Real Application Clusters）环境中获取当前存在锁争用（blocking locks）的会话信息。查询结果提供了关于阻塞会话的各种细节，包括锁定的对象、会话状态、等待时间和可能的解锁命令等
     * --查杀步骤：查看【等待时间】最长，【RAC_KILL】 ！= 的进行 杀进程
     * --查询跟踪卡顿的阻塞锁会话进程SQL
     */
    List<DeadLockRac> getDeadLockSessionV2Rac();
    /**
     * Slow版本
     */
    List<DeadLock> getDeadLockSessionV3Slow();

    /**
     * 形如：ALTER SYSTEM KILL SESSION '4150,14295,@1' immediate ;
     * @param sessionStr '4150,14295,@1'
     */
    void killSession(String sessionStr);

}
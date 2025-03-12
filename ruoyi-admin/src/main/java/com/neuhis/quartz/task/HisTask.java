package com.neuhis.quartz.task;

import cn.hutool.core.date.DateUtil;
import com.neuhis.his.domain.dto.DeadLock;
import com.neuhis.his.domain.dto.DeadLockRac;
import com.neuhis.his.push.OracleSlaveDataAutoPushService;
import com.neuhis.his.service.IOracleSysService;
import com.neuhis.his.service.winlis.IWinLisService;
import com.neuhis.quartz.task.common.JobService;
import com.ruoyi.common.config.RuoYiConfig;
import com.neuhis.quartz.task.common.JobSwitchConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * 定时任务调度
 *
 * @author zhangbin
 */
@Component("hisTask")
@Slf4j
public class HisTask {

    @Autowired
    JobService jobService;
    @Autowired
    OracleSlaveDataAutoPushService oracleSlaveDataAutoPushService;
    @Resource(name = "oracleSysService_his")
    private IOracleSysService oracleSysService;
    @Resource(name = "oracleSysService_winlis")
    private IOracleSysService oracleSysWinlisService;
    @Resource(name = "oracleSysService_pacs")
    private IOracleSysService oracleSysPacsService;
    @Autowired
    private RuoYiConfig ruoYiConfig;
    @Autowired
    private IWinLisService winLisService;

    public void pushData()
    {
        System.out.println("执行无参方法");
        log.info("数据推送开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
    }

    public void pushData(String apicode)
    {
        if (ruoYiConfig.isQuzrtzTask() && jobService.isEnable(JobSwitchConstant.comPatientinfo)) {
            log.info("数据推送开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
            oracleSlaveDataAutoPushService.pushData(apicode);
            log.info("数据推送结束" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
        }
    }

    public void pushDataByCompareId(String apicode)
    {
        if (ruoYiConfig.isQuzrtzTask() && jobService.isEnable(JobSwitchConstant.comPatientinfo)) {
            log.info("数据推送开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
            oracleSlaveDataAutoPushService.pushDataByCompareId(apicode);
            log.info("数据推送结束" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
        }
    }

    /**
     * 杀oracle死锁
     */
    public void killDeadLockSession() {
        if (ruoYiConfig.isQuzrtzTask()) {
            log.info("杀oracle死锁开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
            ///List<DeadLock> deadLocks = oracleSysService.getDeadLockSessionV1();
            //deadLocks.forEach(deadLock -> HisTask.this.oracleSysService.killSession(deadLock.getSessionStr()));

            log.info("his oracle 死锁查询");
            List<DeadLockRac> sessionV2Rac = oracleSysService.getDeadLockSessionV2Rac();
            sessionV2Rac.forEach(deadLock -> HisTask.this.oracleSysService.killSession(deadLock.getSessionStr()));
            log.info("杀his oracle死锁结束，被杀进程数量：" + sessionV2Rac.size() + "," + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));

            log.info("winlis oracle 死锁查询");
            sessionV2Rac = oracleSysWinlisService.getDeadLockSessionV2Rac();
            sessionV2Rac.forEach(deadLock -> HisTask.this.oracleSysWinlisService.killSession(deadLock.getSessionStr()));
            log.info("杀winlis oracle死锁结束，被杀进程数量：" + sessionV2Rac.size() + "," + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));

            log.info("pacs oracle 死锁查询");
            sessionV2Rac = oracleSysPacsService.getDeadLockSessionV2Rac();
            sessionV2Rac.forEach(deadLock -> HisTask.this.oracleSysPacsService.killSession(deadLock.getSessionStr()));
            log.info("杀pacs oracle死锁结束，被杀进程数量：" + sessionV2Rac.size() + "," + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
        }
    }

    /*
    * 定时删除日志表数据
    * */
    public void deleteLogData(String tableName,String colName,String days)
    {
        if (ruoYiConfig.isQuzrtzTask()) {
            log.info("日志数据删除开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
            int num = oracleSlaveDataAutoPushService.LogsTimerDel(tableName,colName,days);
            log.info("日志数据删除结束,共删除 "+num+" 条日志。" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
        }
    }
}

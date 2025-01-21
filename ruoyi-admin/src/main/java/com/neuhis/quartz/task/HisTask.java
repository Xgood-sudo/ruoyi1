package com.neuhis.quartz.task;

import cn.hutool.core.date.DateUtil;
import com.neuhis.his.push.OracleSlaveDataAutoPushService;
import com.neuhis.quartz.task.common.JobService;
import com.ruoyi.common.config.RuoYiConfig;
import com.neuhis.quartz.task.common.JobSwitchConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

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

    public void pushData()
    {
        System.out.println("执行无参方法");
        log.info("数据推送开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
    }

    public void pushData(String apicode)
    {
        if (RuoYiConfig.isQuzrtzTask() && jobService.isEnable(JobSwitchConstant.comPatientinfo)) {
            log.info("数据推送开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
            oracleSlaveDataAutoPushService.pushData(apicode);
            log.info("数据推送结束" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
        }
    }
    public void pushDataByCompareId(String apicode)
    {
        if (RuoYiConfig.isQuzrtzTask() && jobService.isEnable(JobSwitchConstant.comPatientinfo)) {
            log.info("数据推送开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
            oracleSlaveDataAutoPushService.pushDataByCompareId(apicode);
            log.info("数据推送结束" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
        }
    }

    /*
    * 定时删除日志表数据
    * */
    public void deleteLogData(String tableName,String colName,String days)
    {
        if (RuoYiConfig.isQuzrtzTask()) {
            log.info("日志数据删除开始" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
            int num = oracleSlaveDataAutoPushService.LogsTimerDel(tableName,colName,days);
            log.info("日志数据删除结束,共删除 "+num+" 条日志。" + DateUtil.format(DateUtil.date(), "yyyy-MM-dd HH:mm:ss"));
        }
    }
}

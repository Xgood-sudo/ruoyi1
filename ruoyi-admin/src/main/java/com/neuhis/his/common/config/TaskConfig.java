package com.neuhis.his.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(
        prefix = "task"
)
public class TaskConfig {
    public TaskConfig() {
    }


    private static boolean updateSexComPatientinfo;
    private static boolean killDeadLockSession;
    //互联互通消息推送
    private static boolean pushMessageToHl7;
    //互联互通消息推送Mysql
    private static boolean pushMessageToHl7Mysql;
    //审方消息推送
    private static boolean pushMessageToShf;
    //联互通消息推送(支付状态)
    private static boolean pushMessagePayConfirmDft;
    //删除数据推送历史日志
    private static boolean deleteLogPushRecordHis;

    public static boolean isUpdateSexComPatientinfo() {
        return updateSexComPatientinfo;
    }

    public void setUpdateSexComPatientinfo(boolean updateSexComPatientinfo) {
        TaskConfig.updateSexComPatientinfo = updateSexComPatientinfo;
    }

    public static boolean isKillDeadLockSession() {
        return killDeadLockSession;
    }

    public void setKillDeadLockSession(boolean killDeadLockSession) {
        TaskConfig.killDeadLockSession = killDeadLockSession;
    }

    public static boolean isPushMessageToHl7() {
        return pushMessageToHl7;
    }

    public void setPushMessageToHl7(boolean pushMessageToHl7) {
        TaskConfig.pushMessageToHl7 = pushMessageToHl7;
    }

    public static boolean isPushMessageToHl7Mysql() {
        return pushMessageToHl7Mysql;
    }

    public void setPushMessageToHl7Mysql(boolean pushMessageToHl7Mysql) {
        TaskConfig.pushMessageToHl7Mysql = pushMessageToHl7Mysql;
    }

    public static boolean isPushMessageToShf() {
        return pushMessageToShf;
    }

    public void setPushMessageToShf(boolean pushMessageToShf) {
        TaskConfig.pushMessageToShf = pushMessageToShf;
    }

    public static boolean isPushMessagePayConfirmDft() {
        return pushMessagePayConfirmDft;
    }

    public void setPushMessagePayConfirmDft(boolean pushMessagePayConfirmDft) {
        TaskConfig.pushMessagePayConfirmDft = pushMessagePayConfirmDft;
    }

    public static boolean isDeleteLogPushRecordHis() {
        return deleteLogPushRecordHis;
    }

    public void setDeleteLogPushRecordHis(boolean deleteLogPushRecordHis) {
        TaskConfig.deleteLogPushRecordHis = deleteLogPushRecordHis;
    }
}

package com.neuhis.his.domain.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeadLockRac {
    private String 数据库服务器;
    private String 登录用户名;
    private String 锁的对象;
    /**
     * 进程id
     */
    private Integer 本进程号SID;
    /**
     * 情况1：(SID:2009)会话 SQL已跑完 ==>忽略
     * 情况2：(SID:4017)会话 正执行SQL：delete xx ==>忽略
     * 情况3：根锁为此会话杀我KILL ME or igore==> 杀我，或者忽略
     * 情况4：<根锁会话>4903 【SID=4903】的SQL阻塞了本语句[5728]杀掉他==> 杀掉这个：【SID】
     */
    private String 阻塞SID;
    private String STATUS;
    private String SQL_TEXT;
    private String CLIENT_INFO;
    private String program;
    private String REQUEST;
    private String STATE;
    private String EVENT;
    /**
     * 电脑ip
     */
    private String MACHINE;
    private String LOGON_TIME;
    private String INST_ID;
    /**
     * 等待时间
     */
    private String 等待时间;
    private String BLOCKING_SESSION;
    private String PROGRAM;
    private String sessionStr;
    private String norac_KILL;
    /**
     * 杀锁SQL,形如：
     * ALTER SYSTEM KILL SESSION '6439,1899,@2' immediate ;
     */
    private String rac_KILL;

    public DeadLockRac() {
    }

    public DeadLockRac(Integer 本进程号SID, String 阻塞SID, String sessionStr) {
        this.本进程号SID = 本进程号SID;
        this.阻塞SID = 阻塞SID;
        this.sessionStr = sessionStr;
    }

    @Override
    public String toString() {
        return "DeadLockRac{" +
                "本进程号SID=" + 本进程号SID +
                ", 阻塞SID='" + 阻塞SID + '\'' +
                ", rac_KILL='" + rac_KILL + '\'' +
                '}';
    }
}

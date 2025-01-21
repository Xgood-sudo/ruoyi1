package com.neuhis.his.common;


import cn.hutool.core.date.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

public class PushControlArg {

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date currentTime;

    private String currentTimeStr;

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(Date currentTime) {
        this.currentTime = currentTime;
        this.currentTimeStr = DateUtil.format(this.currentTime,"yyyy-MM-dd HH:mm:ss");
    }

    public String getCurrentTimeStr() {
        return currentTimeStr;
    }

    public void setCurrentTimeStr(String currentTimeStr) {
        this.currentTimeStr = currentTimeStr;
    }
}

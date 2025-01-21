package com.neuhis.his.domain.entity.items;

import com.ruoyi.common.utils.DateUtils;
import com.neuhis.his.domain.entity.FinIprInmaininfo;
import com.neuhis.his.domain.entity.FinOprRegister;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.util.Date;
import java.util.Objects;

@Data
public class PVisit {

    /**
     * 最后一次入院日期
     */
    private Date inTime;

    /**
     * 最后一次出院日期
     */
    private Date outTime;

    /**
     * 住院天数
     */
    private int inDays=0;

    private FinOprRegister finOprRegister;

    private FinIprInmaininfo finIprInmaininfo;

    public void init(){
        if(!Objects.isNull(finIprInmaininfo)){
            this.inTime = finIprInmaininfo.getInDate()!=null?finIprInmaininfo.getInDate():null;
            this.outTime = finIprInmaininfo.getOutDate()!=null?finIprInmaininfo.getOutDate():null;
        }
    }

    public int getInDays() {
        if (!Objects.isNull(inTime) && !Objects.isNull(outTime)) {
            return DateUtils.differentDaysByMillisecond(inTime, outTime);
        }
        return 0;
    }


}

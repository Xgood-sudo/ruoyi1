package com.neuhis.his.service;

import com.neuhis.his.domain.entity.Hl7MessageRecord;
import com.neuhis.his.domain.entity.PushMessageRecorShf;

import java.util.List;

public interface IPushMessageRecorShfService {


    int insert(PushMessageRecorShf record);

    int insertSelective(PushMessageRecorShf record);

    int deleteByPrimaryKey(String msgId);

    PushMessageRecorShf selectByPrimaryKey(String msgId);

    int updateByPrimaryKeySelective(PushMessageRecorShf record);


    int updateByPrimaryKey(PushMessageRecorShf record);

    List<PushMessageRecorShf> selectListNeedPush();

    List<PushMessageRecorShf> selectListNeedPushSuccse(PushMessageRecorShf record);

    List<PushMessageRecorShf> selectListNeedPushFail(PushMessageRecorShf record);
}

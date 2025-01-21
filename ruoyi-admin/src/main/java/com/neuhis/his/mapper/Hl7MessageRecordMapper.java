package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.Hl7MessageRecord;

import java.util.List;

public interface Hl7MessageRecordMapper {
    int deleteByPrimaryKey(String msgId);

    int insert(Hl7MessageRecord record);

    int insertSelective(Hl7MessageRecord record);

    Hl7MessageRecord selectByPrimaryKey(String msgId);

    int updateByPrimaryKeySelective(Hl7MessageRecord record);

    int updateByPrimaryKey(Hl7MessageRecord record);

    List<Hl7MessageRecord> selectList(Hl7MessageRecord record);

    List<Hl7MessageRecord> selectListNeedPush();

    List<Hl7MessageRecord> selectListNeedBuluPush();

    List<Hl7MessageRecord> selectListNeedPushSuccse(Hl7MessageRecord record);

    List<Hl7MessageRecord> selectListNeedPushFail(Hl7MessageRecord record);

    int deleteHl7MessageRecordHis();
}
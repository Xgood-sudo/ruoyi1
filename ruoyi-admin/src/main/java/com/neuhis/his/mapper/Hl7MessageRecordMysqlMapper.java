package com.neuhis.his.mapper;

import java.util.List;

import com.neuhis.his.domain.entity.Hl7MessageRecord;
import com.neuhis.his.domain.entity.Hl7MessageRecordMysql;

/**
 * 互联互通消息记录Mapper接口
 * 
 * @author zhangbin
 * @date 2024-01-29
 */
public interface Hl7MessageRecordMysqlMapper 
{
    /**
     * 查询互联互通消息记录
     * 
     * @param msgId 互联互通消息记录主键
     * @return 互联互通消息记录
     */
    public Hl7MessageRecordMysql selectHl7MessageRecordMysqlByMsgId(Long msgId);

    /**
     * 查询互联互通消息记录列表
     * 
     * @param hl7MessageRecordMysql 互联互通消息记录
     * @return 互联互通消息记录集合
     */
    public List<Hl7MessageRecordMysql> selectHl7MessageRecordMysqlList(Hl7MessageRecordMysql hl7MessageRecordMysql);

    /**
     * 新增互联互通消息记录
     * 
     * @param hl7MessageRecordMysql 互联互通消息记录
     * @return 结果
     */
    public int insertHl7MessageRecordMysql(Hl7MessageRecordMysql hl7MessageRecordMysql);

    /**
     * 修改互联互通消息记录
     * 
     * @param hl7MessageRecordMysql 互联互通消息记录
     * @return 结果
     */
    public int updateHl7MessageRecordMysql(Hl7MessageRecordMysql hl7MessageRecordMysql);

    /**
     * 删除互联互通消息记录
     * 
     * @param msgId 互联互通消息记录主键
     * @return 结果
     */
    public int deleteHl7MessageRecordMysqlByMsgId(Long msgId);

    /**
     * 批量删除互联互通消息记录
     * 
     * @param msgIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHl7MessageRecordMysqlByMsgIds(String[] msgIds);

    List<Hl7MessageRecordMysql> selectListNeedPush();

    List<Hl7MessageRecordMysql> selectListNeedBuluPush();

    List<Hl7MessageRecordMysql> selectListNeedPushSuccse(Hl7MessageRecordMysql record);

    List<Hl7MessageRecordMysql> selectListNeedPushFail(Hl7MessageRecordMysql record);

    int deleteHl7MessageRecordHis();
}

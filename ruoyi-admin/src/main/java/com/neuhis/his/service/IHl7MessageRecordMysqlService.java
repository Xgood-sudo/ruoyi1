package com.neuhis.his.service;

import java.util.List;

import com.neuhis.his.domain.entity.Hl7MessageRecord;
import com.neuhis.his.domain.entity.Hl7MessageRecordMysql;

/**
 * 互联互通消息记录Service接口
 * 
 * @author zhangbin
 * @date 2024-01-29
 */
public interface IHl7MessageRecordMysqlService 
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
     * 批量删除互联互通消息记录
     * 
     * @param msgIds 需要删除的互联互通消息记录主键集合
     * @return 结果
     */
    public int deleteHl7MessageRecordMysqlByMsgIds(String msgIds);

    /**
     * 删除互联互通消息记录信息
     * 
     * @param msgId 互联互通消息记录主键
     * @return 结果
     */
    public int deleteHl7MessageRecordMysqlByMsgId(Long msgId);

    List<Hl7MessageRecordMysql> selectListNeedPush();

    List<Hl7MessageRecordMysql> selectListNeedPushSuccse(Hl7MessageRecordMysql record);

    List<Hl7MessageRecordMysql> selectListNeedPushFail(Hl7MessageRecordMysql record);

    int deleteHl7MessageRecordHis();
}

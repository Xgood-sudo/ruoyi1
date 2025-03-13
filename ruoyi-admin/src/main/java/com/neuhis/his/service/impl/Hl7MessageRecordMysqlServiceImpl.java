package com.neuhis.his.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.neuhis.his.domain.entity.Hl7MessageRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.Hl7MessageRecordMysqlMapper;
import com.neuhis.his.domain.entity.Hl7MessageRecordMysql;
import com.neuhis.his.service.IHl7MessageRecordMysqlService;
import com.ruoyi.common.core.text.Convert;

/**
 * 互联互通消息记录Service业务层处理
 * 
 * @author zhangbin
 * @date 2024-01-29
 */
@Service
public class Hl7MessageRecordMysqlServiceImpl implements IHl7MessageRecordMysqlService 
{
    @Autowired
    private Hl7MessageRecordMysqlMapper hl7MessageRecordMysqlMapper;

    /**
     * 查询互联互通消息记录
     * 
     * @param msgId 互联互通消息记录主键
     * @return 互联互通消息记录
     */
    @Override
    public Hl7MessageRecordMysql selectHl7MessageRecordMysqlByMsgId(Long msgId)
    {
        return hl7MessageRecordMysqlMapper.selectHl7MessageRecordMysqlByMsgId(msgId);
    }

    /**
     * 查询互联互通消息记录列表
     * 
     * @param hl7MessageRecordMysql 互联互通消息记录
     * @return 互联互通消息记录
     */
    @Override
    public List<Hl7MessageRecordMysql> selectHl7MessageRecordMysqlList(Hl7MessageRecordMysql hl7MessageRecordMysql)
    {
        return hl7MessageRecordMysqlMapper.selectHl7MessageRecordMysqlList(hl7MessageRecordMysql);
    }

    /**
     * 新增互联互通消息记录
     * 
     * @param hl7MessageRecordMysql 互联互通消息记录
     * @return 结果
     */
    @Override
    public int insertHl7MessageRecordMysql(Hl7MessageRecordMysql hl7MessageRecordMysql)
    {
        hl7MessageRecordMysql.setCreateTime(DateUtils.getNowDate());
        return hl7MessageRecordMysqlMapper.insertHl7MessageRecordMysql(hl7MessageRecordMysql);
    }

    /**
     * 修改互联互通消息记录
     * 
     * @param hl7MessageRecordMysql 互联互通消息记录
     * @return 结果
     */
    @Override
    public int updateHl7MessageRecordMysql(Hl7MessageRecordMysql hl7MessageRecordMysql)
    {
        hl7MessageRecordMysql.setUpdateTime(DateUtils.getNowDate());
        return hl7MessageRecordMysqlMapper.updateHl7MessageRecordMysql(hl7MessageRecordMysql);
    }

    /**
     * 批量删除互联互通消息记录
     * 
     * @param msgIds 需要删除的互联互通消息记录主键
     * @return 结果
     */
    @Override
    public int deleteHl7MessageRecordMysqlByMsgIds(String msgIds)
    {
        return hl7MessageRecordMysqlMapper.deleteHl7MessageRecordMysqlByMsgIds(Convert.toStrArray(msgIds));
    }

    /**
     * 删除互联互通消息记录信息
     * 
     * @param msgId 互联互通消息记录主键
     * @return 结果
     */
    @Override
    public int deleteHl7MessageRecordMysqlByMsgId(Long msgId)
    {
        return hl7MessageRecordMysqlMapper.deleteHl7MessageRecordMysqlByMsgId(msgId);
    }

    @Override
    public List<Hl7MessageRecordMysql> selectListNeedPush() {
        return hl7MessageRecordMysqlMapper.selectListNeedPush();
    }

    @Override
    public List<Hl7MessageRecordMysql> selectListNeedPushSuccse(Hl7MessageRecordMysql record) {
        return hl7MessageRecordMysqlMapper.selectListNeedPushSuccse(record);
    }

    @Override
    public List<Hl7MessageRecordMysql> selectListNeedPushFail(Hl7MessageRecordMysql record) {
        return hl7MessageRecordMysqlMapper.selectListNeedPushFail(record);
    }

    @Override
    public int deleteHl7MessageRecordHis() {
        return hl7MessageRecordMysqlMapper.deleteHl7MessageRecordHis();
    }
}

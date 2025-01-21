package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.entity.Hl7MessageRecord;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.PushMessageRecorShfMapper;
import com.neuhis.his.domain.entity.PushMessageRecorShf;
import com.neuhis.his.service.IPushMessageRecorShfService;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
public class PushMessageRecorShfServiceImpl implements IPushMessageRecorShfService {

    @Resource
    private PushMessageRecorShfMapper pushMessageRecorShfMapper;

    @Override
    public int insert(PushMessageRecorShf record) {
        return pushMessageRecorShfMapper.insert(record);
    }

    @Override
    public int insertSelective(PushMessageRecorShf record) {
        return pushMessageRecorShfMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String msgId) {
        return pushMessageRecorShfMapper.deleteByPrimaryKey(msgId);
    }

    @Override
    public PushMessageRecorShf selectByPrimaryKey(String msgId) {
        return pushMessageRecorShfMapper.selectByPrimaryKey(msgId);
    }

    @Override
    public int updateByPrimaryKeySelective(PushMessageRecorShf record) {
        return pushMessageRecorShfMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(PushMessageRecorShf record) {
        return pushMessageRecorShfMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<PushMessageRecorShf> selectListNeedPush() {
        return pushMessageRecorShfMapper.selectListNeedPush();
    }

    @Override
    public List<PushMessageRecorShf> selectListNeedPushSuccse(PushMessageRecorShf record) {
        return pushMessageRecorShfMapper.selectListNeedPushSuccse(record);
    }

    @Override
    public List<PushMessageRecorShf> selectListNeedPushFail(PushMessageRecorShf record) {
        return pushMessageRecorShfMapper.selectListNeedPushFail(record);
    }
}

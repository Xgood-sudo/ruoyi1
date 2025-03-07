package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.his.FinIpbItemlistMapper;
import com.neuhis.his.domain.entity.his.FinIpbItemlist;
import com.neuhis.his.service.his.IFinIpbItemlistService;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class FinIpbItemlistServiceImpl implements IFinIpbItemlistService {

    @Resource
    private FinIpbItemlistMapper finIpbItemlistMapper;

    @Override
    public int deleteByPrimaryKey(String recipeNo,String transType,Integer sequenceNo) {
        return finIpbItemlistMapper.deleteByPrimaryKey(recipeNo,transType,sequenceNo);
    }

    @Override
    public int insert(FinIpbItemlist record) {
        return finIpbItemlistMapper.insert(record);
    }

    @Override
    public int insertSelective(FinIpbItemlist record) {
        return finIpbItemlistMapper.insertSelective(record);
    }

    @Override
    public FinIpbItemlist selectByPrimaryKey(String recipeNo,String transType,Integer sequenceNo) {
        return finIpbItemlistMapper.selectByPrimaryKey(recipeNo,transType,sequenceNo);
    }

    @Override
    public FinIpbItemlist selectByPrimaryKeyCache(String recipeNo,String transType,Integer sequenceNo) {
        FinIpbItemlist model = RedisUtils.get(GlobalConstants.REDIS_FinIpbItemlist + transType + recipeNo + sequenceNo, FinIpbItemlist.class);
        try {
            if (model == null) {
                model = finIpbItemlistMapper.selectByPrimaryKey(recipeNo,transType,sequenceNo);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_FinIpbItemlist + transType + recipeNo + sequenceNo, model, 60L * 60 * 24 * 15);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(FinIpbItemlist record) {
        return finIpbItemlistMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinIpbItemlist record) {
        return finIpbItemlistMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<FinIpbItemlist> selectList(FinIpbItemlist record){
        return finIpbItemlistMapper.selectList(record);
    }

    @Override
    public List<FinIpbItemlist> selectListNeedPush(FinIpbItemlist record){
        return finIpbItemlistMapper.selectListNeedPush(record);
    }

    @Override
    public String selectSeq(){
        return finIpbItemlistMapper.selectSeq();
    }
}

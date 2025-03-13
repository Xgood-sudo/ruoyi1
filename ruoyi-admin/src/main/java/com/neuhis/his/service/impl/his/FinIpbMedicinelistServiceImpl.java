package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.his.FinIpbMedicinelistMapper;
import com.neuhis.his.domain.entity.his.FinIpbMedicinelist;
import com.neuhis.his.service.his.IFinIpbMedicinelistService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class FinIpbMedicinelistServiceImpl implements IFinIpbMedicinelistService {

    @Resource
    private FinIpbMedicinelistMapper finIpbMedicinelistMapper;

    @Override
    public int deleteByPrimaryKey(String recipeNo,String transType,Integer sequenceNo) {
        return finIpbMedicinelistMapper.deleteByPrimaryKey(recipeNo,transType,sequenceNo);
    }

    @Override
    public int insert(FinIpbMedicinelist record) {
        return finIpbMedicinelistMapper.insert(record);
    }

    @Override
    public int insertSelective(FinIpbMedicinelist record) {
        return finIpbMedicinelistMapper.insertSelective(record);
    }

    @Override
    public FinIpbMedicinelist selectByPrimaryKey(String recipeNo,String transType,Integer sequenceNo) {
        return finIpbMedicinelistMapper.selectByPrimaryKey(recipeNo,transType,sequenceNo);
    }

    @Override
    public FinIpbMedicinelist selectByPrimaryKeyCache(String recipeNo,String transType,Integer sequenceNo) {
        FinIpbMedicinelist model = RedisUtils.get(GlobalConstants.REDIS_FinIpbMedicinelist + transType + recipeNo + sequenceNo, FinIpbMedicinelist.class);
        try {
            if (model == null) {
                model = finIpbMedicinelistMapper.selectByPrimaryKey(recipeNo,transType,sequenceNo);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_FinIpbMedicinelist + transType + recipeNo + sequenceNo, model, 60L * 60 * 24 * 15);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(FinIpbMedicinelist record) {
        return finIpbMedicinelistMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinIpbMedicinelist record) {
        return finIpbMedicinelistMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<FinIpbMedicinelist> selectList(FinIpbMedicinelist record){
        return finIpbMedicinelistMapper.selectList(record);
    }

    @Override
    public List<FinIpbMedicinelist> selectListNeedPush(FinIpbMedicinelist record){
        return finIpbMedicinelistMapper.selectListNeedPush(record);
    }
}

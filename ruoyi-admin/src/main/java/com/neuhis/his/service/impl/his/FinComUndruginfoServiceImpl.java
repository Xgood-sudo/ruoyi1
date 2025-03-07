package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.his.FinComUndruginfoMapper;
import com.neuhis.his.domain.entity.his.FinComUndruginfo;
import com.neuhis.his.service.his.IFinComUndruginfoService;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class FinComUndruginfoServiceImpl implements IFinComUndruginfoService {

    @Resource
    private FinComUndruginfoMapper finComUndruginfoMapper;

    @Override
    public int deleteByPrimaryKey(String itemCode) {
        return finComUndruginfoMapper.deleteByPrimaryKey(itemCode);
    }

    @Override
    public int insert(FinComUndruginfo record) {
        return finComUndruginfoMapper.insert(record);
    }

    @Override
    public int insertSelective(FinComUndruginfo record) {
        return finComUndruginfoMapper.insertSelective(record);
    }

    @Override
    public FinComUndruginfo selectByPrimaryKey(String itemCode) {
        return finComUndruginfoMapper.selectByPrimaryKey(itemCode);
    }

    @Override
    public FinComUndruginfo selectByPrimaryKeyCache(String itemCode) {
        if(StringUtils.isBlank(itemCode)) return null;
        FinComUndruginfo model = RedisUtils.get(GlobalConstants.REDIS_UNDRUGINFO + itemCode, FinComUndruginfo.class);
        if (model == null) {
            model = finComUndruginfoMapper.selectByPrimaryKey(itemCode);
            if (model != null) {
                RedisUtils.set(GlobalConstants.REDIS_UNDRUGINFO + itemCode, model, 60L * 60 * 24 * 3);
            }
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(FinComUndruginfo record) {
        return finComUndruginfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinComUndruginfo record) {
        return finComUndruginfoMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<FinComUndruginfo> selectList(FinComUndruginfo record){
        return finComUndruginfoMapper.selectList(record);
    }

    @Override
    public String selectSeq(){
        return finComUndruginfoMapper.selectSeq();
    }
}

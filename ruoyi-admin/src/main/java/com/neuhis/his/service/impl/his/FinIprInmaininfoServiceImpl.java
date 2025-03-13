package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import com.neuhis.his.mapper.his.ComPatientinfoMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.domain.entity.his.FinIprInmaininfo;
import com.neuhis.his.mapper.his.FinIprInmaininfoMapper;
import com.neuhis.his.service.his.IFinIprInmaininfoService;

import java.util.Date;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class FinIprInmaininfoServiceImpl implements IFinIprInmaininfoService {

    @Resource
    private ComPatientinfoMapper comPatientinfoMapper;
    @Resource
    private FinIprInmaininfoMapper finIprInmaininfoMapper;

    @Override
    public Date getSysDateTime() {
        return comPatientinfoMapper.getSysDateTime();
    }

    @Override
    public int deleteByPrimaryKey(String inpatientNo) {
        return finIprInmaininfoMapper.deleteByPrimaryKey(inpatientNo);
    }

    @Override
    public int insert(FinIprInmaininfo record) {
        return finIprInmaininfoMapper.insert(record);
    }

    @Override
    public int insertSelective(FinIprInmaininfo record) {
        return finIprInmaininfoMapper.insertSelective(record);
    }

    @Override
    public FinIprInmaininfo selectByPrimaryKey(String inpatientNo) {
        return finIprInmaininfoMapper.selectByPrimaryKey(inpatientNo);
    }

    @Override
    public FinIprInmaininfo selectByPrimaryKeyCache(String inpatientNo) {
        FinIprInmaininfo model = RedisUtils.get(GlobalConstants.REDIS_INMAININFO + inpatientNo, FinIprInmaininfo.class);
        try {
            if (model == null) {
                model = finIprInmaininfoMapper.selectByPrimaryKey(inpatientNo);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_INMAININFO + inpatientNo, model, 60L * 60 * 24 * 5);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(FinIprInmaininfo record) {
        return finIprInmaininfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinIprInmaininfo record) {
        return finIprInmaininfoMapper.updateByPrimaryKey(record);
    }

    @Override
    public int updateCostByPrimaryKey(FinIprInmaininfo record) {
        return finIprInmaininfoMapper.updateCostByPrimaryKey(record);
    }

}


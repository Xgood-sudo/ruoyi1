package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.NsrNisRecordDetail;
import com.neuhis.his.mapper.his.NsrNisRecordDetailMapper;
import com.neuhis.his.service.his.INsrNisRecordDetailService;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class NsrNisRecordDetailServiceImpl implements INsrNisRecordDetailService {

    @Autowired
    private NsrNisRecordDetailMapper nsrNisRecordDetailMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return nsrNisRecordDetailMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(NsrNisRecordDetail record) {
        return nsrNisRecordDetailMapper.insert(record);
    }

    @Override
    public int insertSelective(NsrNisRecordDetail record) {
        return nsrNisRecordDetailMapper.insertSelective(record);
    }

    @Override
    public NsrNisRecordDetail selectByPrimaryKey(Long id) {
        return nsrNisRecordDetailMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(NsrNisRecordDetail record) {
        return nsrNisRecordDetailMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(NsrNisRecordDetail record) {
        return nsrNisRecordDetailMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<NsrNisRecordDetail> selectList(NsrNisRecordDetail record) {
        return nsrNisRecordDetailMapper.selectList(record);
    }

    @Override
    public List<NsrNisRecordDetail> selectListCache(String inPatientNo) {
        if(StringUtils.isBlank(inPatientNo)) return new ArrayList<NsrNisRecordDetail>();
        List<NsrNisRecordDetail> model = RedisUtils.get(GlobalConstants.REDIS_NsrNisRecordDetailList + inPatientNo, List.class);
        try {
            if (model == null) {
                NsrNisRecordDetail nsrNisRecordDetailParam = new NsrNisRecordDetail();
                nsrNisRecordDetailParam.setInpatientNo(inPatientNo);
                model = nsrNisRecordDetailMapper.selectList(nsrNisRecordDetailParam);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_NsrNisRecordDetailList + inPatientNo, model, 60L * 60 * 30);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }
}

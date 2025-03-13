package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.DawnCodeInfo;
import com.neuhis.his.mapper.his.DawnCodeInfoMapper;
import com.neuhis.his.service.his.IDawnCodeInfoService;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class DawnCodeInfoServiceImpl implements IDawnCodeInfoService {

    @Autowired
    private DawnCodeInfoMapper dawnCodeInfoMapper;

    @Override
    public int insert(DawnCodeInfo record) {
        return dawnCodeInfoMapper.insert(record);
    }

    @Override
    public int insertSelective(DawnCodeInfo record) {
        return dawnCodeInfoMapper.insertSelective(record);
    }

    @Override
    public List<DawnCodeInfo> selectList(DawnCodeInfo record){
        return dawnCodeInfoMapper.selectList(record);
    }
}

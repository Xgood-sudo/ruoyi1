package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.service.his.IMetOrdeExampartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.MetOrdeExampart;
import com.neuhis.his.mapper.his.MetOrdeExampartMapper;

import java.util.List;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class MetOrdeExampartServiceImpl implements IMetOrdeExampartService {

    @Autowired
    private MetOrdeExampartMapper metOrdeExampartMapper;

    @Override
    public int insert(MetOrdeExampart record) {
        if(StringUtils.isBlank(record.getExamPartId())){
            record.setExamPartId(selectSeq());
        }
        return metOrdeExampartMapper.insert(record);
    }

    @Override
    public int insertSelective(MetOrdeExampart record) {
        return metOrdeExampartMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String examPartId) {
        return metOrdeExampartMapper.deleteByPrimaryKey(examPartId);
    }

    @Override
    public MetOrdeExampart selectByPrimaryKey(String examPartId) {
        return metOrdeExampartMapper.selectByPrimaryKey(examPartId);
    }

    @Override
    public int updateByPrimaryKeySelective(MetOrdeExampart record) {
        return metOrdeExampartMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetOrdeExampart record) {
        return metOrdeExampartMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<MetOrdeExampart> selectList(MetOrdeExampart record) {
        return metOrdeExampartMapper.selectList(record);
    }

    @Override
    public String selectSeq(){
        return metOrdeExampartMapper.selectSeq();
    }
}


package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.service.his.IMetOrdeBigexampartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.his.MetOrdeBigexampartMapper;
import com.neuhis.his.domain.entity.his.MetOrdeBigexampart;

import java.util.List;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class MetOrdeBigexampartServiceImpl implements IMetOrdeBigexampartService {

    @Autowired
    private MetOrdeBigexampartMapper metOrdeBigexampartMapper;

    @Override
    public int insert(MetOrdeBigexampart record) {
        if(StringUtils.isBlank(record.getBigExamPartId())){
            record.setBigExamPartId(selectSeq());
        }
        return metOrdeBigexampartMapper.insert(record);
    }

    @Override
    public int insertSelective(MetOrdeBigexampart record) {
        return metOrdeBigexampartMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String bigExamPartId) {
        return metOrdeBigexampartMapper.deleteByPrimaryKey(bigExamPartId);
    }

    @Override
    public MetOrdeBigexampart selectByPrimaryKey(String bigExamPartId) {
        return metOrdeBigexampartMapper.selectByPrimaryKey(bigExamPartId);
    }

    @Override
    public int updateByPrimaryKeySelective(MetOrdeBigexampart record) {
        return metOrdeBigexampartMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetOrdeBigexampart record) {
        return metOrdeBigexampartMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<MetOrdeBigexampart> selectList(MetOrdeBigexampart record) {
        return metOrdeBigexampartMapper.selectList(record);
    }

    @Override
    public String selectSeq(){
        return metOrdeBigexampartMapper.selectSeq();
    }
}


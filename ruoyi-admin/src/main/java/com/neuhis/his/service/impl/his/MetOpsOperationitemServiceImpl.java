package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.MetOpsOperationitem;
import com.neuhis.his.mapper.his.MetOpsOperationitemMapper;
import com.neuhis.his.service.his.IMetOpsOperationitemService;

import java.util.List;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class MetOpsOperationitemServiceImpl implements IMetOpsOperationitemService {

    @Autowired
    private MetOpsOperationitemMapper metOpsOperationitemMapper;

    @Override
    public int deleteByPrimaryKey(String operationno,String itemCode) {
        return metOpsOperationitemMapper.deleteByPrimaryKey(operationno,itemCode);
    }

    @Override
    public int insert(MetOpsOperationitem record) {
        return metOpsOperationitemMapper.insert(record);
    }

    @Override
    public int insertSelective(MetOpsOperationitem record) {
        return metOpsOperationitemMapper.insertSelective(record);
    }

    @Override
    public MetOpsOperationitem selectByPrimaryKey(String operationno,String itemCode) {
        return metOpsOperationitemMapper.selectByPrimaryKey(operationno,itemCode);
    }

    @Override
    public int updateByPrimaryKeySelective(MetOpsOperationitem record) {
        return metOpsOperationitemMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetOpsOperationitem record) {
        return metOpsOperationitemMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<MetOpsOperationitem> selectList(MetOpsOperationitem record) {
        return metOpsOperationitemMapper.selectList(record);
    }


}

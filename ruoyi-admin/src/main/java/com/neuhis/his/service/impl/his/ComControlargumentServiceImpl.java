package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.his.ComControlargumentMapper;
import com.neuhis.his.domain.entity.his.ComControlargument;
import com.neuhis.his.service.his.IComControlargumentService;

@Service
@DataSource(value = DataSourceType.SLAVE)
public class ComControlargumentServiceImpl implements IComControlargumentService {

    @Resource
    private ComControlargumentMapper comControlargumentMapper;

    @Override
    public int deleteByPrimaryKey(String controlCode) {
        return comControlargumentMapper.deleteByPrimaryKey(controlCode);
    }

    @Override
    public int insert(ComControlargument record) {
        return comControlargumentMapper.insert(record);
    }

    @Override
    public int insertSelective(ComControlargument record) {
        return comControlargumentMapper.insertSelective(record);
    }

    @Override
    public ComControlargument selectByPrimaryKey(String controlCode) {
        return comControlargumentMapper.selectByPrimaryKey(controlCode);
    }

    @Override
    public int updateByPrimaryKeySelective(ComControlargument record) {
        return comControlargumentMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(ComControlargument record) {
        return comControlargumentMapper.updateByPrimaryKey(record);
    }

}

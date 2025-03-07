package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.his.FinOpbAccountlistMapper;
import com.neuhis.his.domain.entity.his.FinOpbAccountlist;
import com.neuhis.his.service.his.IFinOpbAccountlistService;

@DataSource(value = DataSourceType.SLAVE)
@Service
public class FinOpbAccountlistServiceImpl implements IFinOpbAccountlistService {

    @Resource
    private FinOpbAccountlistMapper finOpbAccountlistMapper;

    @Override
    public int insert(FinOpbAccountlist record) {
        return finOpbAccountlistMapper.insert(record);
    }

    @Override
    public int insertSelective(FinOpbAccountlist record) {
        return finOpbAccountlistMapper.insertSelective(record);
    }

}

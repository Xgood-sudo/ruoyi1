package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.his.FinOpbAccountMapper;
import com.neuhis.his.domain.entity.his.FinOpbAccount;
import com.neuhis.his.service.his.IFinOpbAccountService;

@DataSource(value = DataSourceType.SLAVE)
@Service
public class FinOpbAccountServiceImpl implements IFinOpbAccountService {

    @Resource
    private FinOpbAccountMapper finOpbAccountMapper;

    @Override
    public int deleteByPrimaryKey(String accountNo) {
        return finOpbAccountMapper.deleteByPrimaryKey(accountNo);
    }

    @Override
    public int insert(FinOpbAccount record) {
        return finOpbAccountMapper.insert(record);
    }

    @Override
    public int insertSelective(FinOpbAccount record) {
        return finOpbAccountMapper.insertSelective(record);
    }

    @Override
    public FinOpbAccount selectByPrimaryKey(String accountNo) {
        return finOpbAccountMapper.selectByPrimaryKey(accountNo);
    }

    @Override
    public FinOpbAccount selectByCardNo(String cardNo) {
        return finOpbAccountMapper.selectByCardNo(cardNo);
    }

    @Override
    public int updateByPrimaryKeySelective(FinOpbAccount record) {
        return finOpbAccountMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinOpbAccount record) {
        return finOpbAccountMapper.updateByPrimaryKey(record);
    }

}

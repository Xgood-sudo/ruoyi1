package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

import com.neuhis.his.domain.entity.his.FinOprRegister;
import com.neuhis.his.mapper.his.FinOprRegisterMapper;
import com.neuhis.his.service.his.IFinOprRegisterService;

import java.util.List;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class FinOprRegisterServiceImpl implements IFinOprRegisterService {

    @Resource
    private FinOprRegisterMapper finOprRegisterMapper;

    @Override
    public int deleteByPrimaryKey(String clinicCode, String transType) {
        return finOprRegisterMapper.deleteByPrimaryKey(clinicCode, transType);
    }

    @Override
    public int insert(FinOprRegister record) {
        return finOprRegisterMapper.insert(record);
    }

    @Override
    public int insertSelective(FinOprRegister record) {
        return finOprRegisterMapper.insertSelective(record);
    }

    @Override
    public FinOprRegister selectByPrimaryKey(String clinicCode, String transType) {
        return finOprRegisterMapper.selectByPrimaryKey(clinicCode, transType);
    }

    @Override
    public FinOprRegister selectByPrimaryKeyCache(String clinicCode, String transType) {
        FinOprRegister model = RedisUtils.get(GlobalConstants.REDIS_REGISTER + transType + ":" + clinicCode, FinOprRegister.class);
        try {
            if (model == null) {
                model = finOprRegisterMapper.selectByPrimaryKey(clinicCode, transType);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_REGISTER + transType + ":" + clinicCode, model, 60L * 60 * 24 * 5);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(FinOprRegister record) {
        return finOprRegisterMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinOprRegister record) {
        return finOprRegisterMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<FinOprRegister> selectNeedGenerVoinceList() {
        return finOprRegisterMapper.selectNeedGenerVoinceList();
    }

    @Override
    public String CallInvoiceServer(FinOprRegister finOprRegister) {

        return "generate invoice error";
    }
}


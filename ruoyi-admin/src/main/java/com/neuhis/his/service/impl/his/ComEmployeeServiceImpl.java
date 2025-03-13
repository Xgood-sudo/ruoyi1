package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.his.ComEmployeeMapper;
import com.neuhis.his.domain.entity.his.ComEmployee;
import com.neuhis.his.service.his.IComEmployeeService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class ComEmployeeServiceImpl implements IComEmployeeService {

    @Resource
    private ComEmployeeMapper comEmployeeMapper;

    @Override
    public int deleteByPrimaryKey(String emplCode) {
        return comEmployeeMapper.deleteByPrimaryKey(emplCode);
    }

    @Override
    public int insert(ComEmployee record) {
        return comEmployeeMapper.insert(record);
    }

    @Override
    public int insertSelective(ComEmployee record) {
        return comEmployeeMapper.insertSelective(record);
    }

    @Override
    public ComEmployee selectByPrimaryKey(String emplCode) {
        return comEmployeeMapper.selectByPrimaryKey(emplCode);
    }

    @Override
    public ComEmployee selectByPrimaryKeyCache(String emplCode) {
        ComEmployee model = RedisUtils.get(GlobalConstants.REDIS_EMPLOYEE + emplCode, ComEmployee.class);
        try {
            if (model == null) {
                model = comEmployeeMapper.selectByPrimaryKey(emplCode);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_EMPLOYEE + emplCode, model, 60L * 60 * 24 * 15);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public ComEmployee selectAllInfoByPrimaryKey(String emplCode) {
        return comEmployeeMapper.selectByPrimaryKey(emplCode);
    }

    @Override
    public int updateByPrimaryKeySelective(ComEmployee record) {
        return comEmployeeMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(ComEmployee record) {
        return comEmployeeMapper.updateByPrimaryKey(record);
    }

    public List<ComEmployee> selectList(ComEmployee record){
        return comEmployeeMapper.selectList(record);
    }

    @Override
    public String selectEmpName(String emplCode) {
        if(StringUtils.isBlank(emplCode)) return "";
        ComEmployee comEmployee = comEmployeeMapper.selectByPrimaryKey(emplCode);
        if(comEmployee!=null){
            return comEmployee.getEmplName();
        }else{
            return "";
        }
    }

    @Override
    public String selectEmpNameCache(String emplCode) {
        if(StringUtils.isBlank(emplCode)) return "";
        ComEmployee comEmployee = selectByPrimaryKeyCache(emplCode);
        if(comEmployee!=null){
            return comEmployee.getEmplName();
        }else{
            return "";
        }
    }

}

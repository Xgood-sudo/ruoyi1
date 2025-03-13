package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.domain.entity.his.ComDepartment;
import com.neuhis.his.mapper.his.ComDepartmentMapper;
import com.neuhis.his.service.his.IComDepartmentService;
import org.springframework.transaction.annotation.Transactional;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class ComDepartmentServiceImpl implements IComDepartmentService {

    @Resource
    private ComDepartmentMapper comDepartmentMapper;

    @Override
    public int deleteByPrimaryKey(String deptCode) {
        return comDepartmentMapper.deleteByPrimaryKey(deptCode);
    }

    @Override
    public int insert(ComDepartment record) {
        return comDepartmentMapper.insert(record);
    }

    @Override
    public int insertSelective(ComDepartment record) {
        return comDepartmentMapper.insertSelective(record);
    }

    @Override
    public ComDepartment selectByPrimaryKey(String deptCode) {
        return comDepartmentMapper.selectByPrimaryKey(deptCode);
    }

    @Override
    public ComDepartment selectByPrimaryKeyCache(String deptCode) {
        ComDepartment model = RedisUtils.get(GlobalConstants.REDIS_DEPARTMENT + deptCode, ComDepartment.class);
        try {
            if (model == null) {
                model = comDepartmentMapper.selectByPrimaryKey(deptCode);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_DEPARTMENT + deptCode, model, 60L * 60 * 24 * 15);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(ComDepartment record) {
        return comDepartmentMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(ComDepartment record) {
        return comDepartmentMapper.updateByPrimaryKey(record);
    }

    @Override
    public String getDeptName(String deptCode){
        if(StringUtils.isBlank(deptCode)) return "";
        ComDepartment comDepartment = comDepartmentMapper.selectByPrimaryKey(deptCode);
        if(comDepartment!=null){
            return comDepartment.getDeptName();
        }else{
            return "";
        }
    }

    @Override
    public String getDeptNameCache(String deptCode){
        if(StringUtils.isBlank(deptCode)) return "";
        ComDepartment comDepartment = selectByPrimaryKeyCache(deptCode);
        if(comDepartment!=null){
            return comDepartment.getDeptName();
        }else{
            return "";
        }
    }

    @Override
    public String getBrachNameCache(String deptCode) {
        String rtnStr="";
        if(StringUtils.isBlank(deptCode)) return "";
        ComDepartment comDepartment = selectByPrimaryKeyCache(deptCode);
        if(comDepartment!=null){
            switch (comDepartment.getBrachCode()){
                case "M":
                    rtnStr="总院";
                    break;
                case "D":
                    rtnStr="东院";
                    break;
                case "N":
                    rtnStr="南院";
                    break;
            }
        }
        return rtnStr;
    }
}

package com.neuhis.his.service.impl.his;

import com.neuhis.utils.RedisUtils;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.domain.entity.his.PhaComBaseinfo;
import com.neuhis.his.mapper.his.PhaComBaseinfoMapper;
import com.neuhis.his.service.his.IPhaComBaseinfoService;

import java.util.List;
import java.util.Map;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class PhaComBaseinfoServiceImpl implements IPhaComBaseinfoService {

    @Resource
    private PhaComBaseinfoMapper phaComBaseinfoMapper;

    @Override
    public int deleteByPrimaryKey(String drugCode) {
        return phaComBaseinfoMapper.deleteByPrimaryKey(drugCode);
    }

    @Override
    public int insert(PhaComBaseinfo record) {
        return phaComBaseinfoMapper.insert(record);
    }

    @Override
    public int insertSelective(PhaComBaseinfo record) {
        return phaComBaseinfoMapper.insertSelective(record);
    }

    @Override
    public PhaComBaseinfo selectByPrimaryKey(String drugCode) {
        if(StringUtils.isBlank(drugCode)) return null;
        return phaComBaseinfoMapper.selectByPrimaryKey(drugCode);
    }

    @Override
    public PhaComBaseinfo selectByPrimaryKeyCache(String drugCode) {
        if(StringUtils.isBlank(drugCode)) return null;
        PhaComBaseinfo model = RedisUtils.get(GlobalConstants.REDIS_DRUGINFO + drugCode, PhaComBaseinfo.class);
        if (model == null) {
            model = phaComBaseinfoMapper.selectByPrimaryKey(drugCode);
            if (model != null) {
                RedisUtils.set(GlobalConstants.REDIS_DRUGINFO + drugCode, model, 60L * 60 * 24 * 3);
            }
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(PhaComBaseinfo record) {
        return phaComBaseinfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(PhaComBaseinfo record) {
        return phaComBaseinfoMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<Map<String,String>> selectDrugList(){
        return phaComBaseinfoMapper.selectDrugList();
    }

    @Override
    public List<Map<String, String>> selectDrugListCache() {
        List<Map<String, String>> model = RedisUtils.get(GlobalConstants.REDIS_DRUGINFO2 + "test", List.class);
        try {
            if (model == null) {
                model = phaComBaseinfoMapper.selectDrugList();
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_DRUGINFO2 + "test", model, 60L * 5);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

}

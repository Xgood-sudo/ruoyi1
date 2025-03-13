package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.ComDictionaryTypeEnum;
import com.neuhis.his.common.GlobalConstants;
import com.neuhis.his.common.SexEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.neuhis.his.domain.entity.his.ComDictionary;
import com.neuhis.his.mapper.his.ComDictionaryMapper;
import com.neuhis.his.service.his.IComDictionaryService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;


@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class ComDictionaryServiceImpl implements IComDictionaryService {

    @Resource
    private ComDictionaryMapper comDictionaryMapper;

    @Override
    public int deleteByPrimaryKey(String type, String code) {
        return comDictionaryMapper.deleteByPrimaryKey(type, code);
    }

    @Override
    public int insert(ComDictionary record) {
        return comDictionaryMapper.insert(record);
    }

    @Override
    public int insertSelective(ComDictionary record) {
        return comDictionaryMapper.insertSelective(record);
    }

    @Override
    public ComDictionary selectByPrimaryKey(String type, String code) {
        if(StringUtils.isBlank(code)) return null;
        return comDictionaryMapper.selectByPrimaryKey(type, code);
    }

    @Override
    public ComDictionary selectByPrimaryKeyCache(String type, String code) {
        if(StringUtils.isBlank(code)) return null;
        ComDictionary model = RedisUtils.get(GlobalConstants.REDIS_DICTIONARY + type + ":" + code, ComDictionary.class);
        try {
            if (model == null) {
                model = comDictionaryMapper.selectByPrimaryKey(type, code);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_DICTIONARY + type + ":" + code, model, 60L * 60 * 24 * 15);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public String selectNmaeByPrimaryKey(ComDictionaryTypeEnum type, String code) {
        if(StringUtils.isBlank(code)) return "";
        ComDictionary comDictionary = comDictionaryMapper.selectByPrimaryKey(type.value(), code);
        if (Objects.isNull(comDictionary)) return "";
        return comDictionary.getName() != null ? comDictionary.getName() : "";
    }

    @Override
    public String selectNmaeByPrimaryKeyCache(ComDictionaryTypeEnum type, String code) {
        if(StringUtils.isBlank(code)) return "";
        ComDictionary comDictionary = selectByPrimaryKeyCache(type.value(), code);
        if (Objects.isNull(comDictionary)) return "";
        return comDictionary.getName() != null ? comDictionary.getName() : "";
    }

    @Override
    public int updateByPrimaryKeySelective(ComDictionary record) {
        return comDictionaryMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(ComDictionary record) {
        return comDictionaryMapper.updateByPrimaryKey(record);
    }

    @Override
    public String getCountryByCode(String code) {
        ComDictionary met_mrs_country = comDictionaryMapper.selectByPrimaryKey(ComDictionaryTypeEnum.MET_MRS_COUNTRY.value(), code);
        if (Objects.isNull(met_mrs_country)) return "";
        return met_mrs_country.getName() != null ? met_mrs_country.getName() : "";
    }

    @Override
    public String getSexByCode(String code) {
        String sexStr = "";
        String a=SexEnum.A.value();
        switch (code) {
            case "M":
                sexStr = SexEnum.M.msg();
                break;
            case "F":
                sexStr = SexEnum.F.msg();
                break;
            default:
                sexStr = SexEnum.O.msg();
                break;
        }
        return sexStr;
    }

    @Override
    public String filterSexCode(String code) {
        String sexStr = "";
        String a=SexEnum.A.value();
        switch (code) {
            case "M":
                sexStr = SexEnum.M.value();
                break;
            case "F":
                sexStr = SexEnum.F.value();
                break;
            default:
                sexStr = SexEnum.O.value();
                break;
        }
        return sexStr;
    }

    /**
     * 获取人员类型
     * @param code
     * @return
     */
    @Override
    public String getEmplType(String code) {
        String sexStr = "";
        String a=SexEnum.A.value();
        switch (code) {
            case "D":
                sexStr = "医生";
                break;
            case "N":
                sexStr = "护士";
                break;
            case "F":
                sexStr = "收款员";
                break;
            case "P":
                sexStr = "药师";
                break;
            case "T":
                sexStr = "技师";
                break;
            case "C":
                sexStr = "厨师";
                break;
            case "O":
                sexStr = "其他";
                break;
            default:
                sexStr = "其他";
                break;
        }
        return sexStr;
    }

    @Override
    public List<ComDictionary> selectList(String type){
        return comDictionaryMapper.selectList(type);
    }
}

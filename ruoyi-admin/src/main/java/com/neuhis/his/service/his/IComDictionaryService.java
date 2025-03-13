package com.neuhis.his.service.his;

import com.neuhis.his.common.ComDictionaryTypeEnum;
import com.neuhis.his.domain.entity.his.ComDictionary;

import java.util.List;

public interface IComDictionaryService {


    int deleteByPrimaryKey(String type,String code);

    int insert(ComDictionary record);

    int insertSelective(ComDictionary record);

    ComDictionary selectByPrimaryKey(String type,String code);

    ComDictionary selectByPrimaryKeyCache(String type,String code);

    String selectNmaeByPrimaryKey(ComDictionaryTypeEnum type, String code);

    String selectNmaeByPrimaryKeyCache(ComDictionaryTypeEnum type, String code);

    int updateByPrimaryKeySelective(ComDictionary record);

    int updateByPrimaryKey(ComDictionary record);

    String getCountryByCode(String code);

    String getSexByCode(String code);

    String filterSexCode(String code);

    /**
     * 获取人员类型
     * @param code
     * @return
     */
    String getEmplType(String code);

    List<ComDictionary> selectList(String type);
}

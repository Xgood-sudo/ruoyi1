package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.ComDictionary;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ComDictionaryMapper {
    int deleteByPrimaryKey(@Param("type") String type, @Param("code") String code);

    int insert(ComDictionary record);

    int insertSelective(ComDictionary record);

    ComDictionary selectByPrimaryKey(@Param("type") String type, @Param("code") String code);

    int updateByPrimaryKeySelective(ComDictionary record);

    int updateByPrimaryKey(ComDictionary record);

    List<ComDictionary> selectList(String type);
}
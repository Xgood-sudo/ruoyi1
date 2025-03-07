package com.neuhis.his.mapper.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.entity.his.ComEmployee;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ComEmployeeMapper {
    @DataSource(DataSourceType.SLAVE)
    int deleteByPrimaryKey(String emplCode);

    @DataSource(DataSourceType.SLAVE)
    int insert(ComEmployee record);

    @DataSource(DataSourceType.SLAVE)
    int insertSelective(ComEmployee record);

    @DataSource(DataSourceType.SLAVE)
    ComEmployee selectByPrimaryKey(String emplCode);

    @DataSource(DataSourceType.SLAVE)
    int updateByPrimaryKeySelective(ComEmployee record);

    @DataSource(DataSourceType.SLAVE)
    int updateByPrimaryKey(ComEmployee record);

    @DataSource(DataSourceType.SLAVE)
    List<ComEmployee> selectList(ComEmployee record);
}
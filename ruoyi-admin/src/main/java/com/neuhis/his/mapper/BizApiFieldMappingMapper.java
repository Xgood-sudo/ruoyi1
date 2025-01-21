package com.neuhis.his.mapper;

import java.util.List;
import com.neuhis.his.domain.BizApiFieldMapping;

/**
 * 接口字段引射关系Mapper接口
 * 
 * @author zhangbin
 * @date 2024-06-13
 */
public interface BizApiFieldMappingMapper 
{
    /**
     * 查询接口字段引射关系
     * 
     * @param mappingId 接口字段引射关系主键
     * @return 接口字段引射关系
     */
    public BizApiFieldMapping selectBizApiFieldMappingByMappingId(Long mappingId);

    /**
     * 查询接口字段引射关系列表
     * 
     * @param bizApiFieldMapping 接口字段引射关系
     * @return 接口字段引射关系集合
     */
    public List<BizApiFieldMapping> selectBizApiFieldMappingList(BizApiFieldMapping bizApiFieldMapping);

    public List<BizApiFieldMapping> selectBizApiFieldMappingListByApiCode(String apiCode);

    /**
     * 新增接口字段引射关系
     * 
     * @param bizApiFieldMapping 接口字段引射关系
     * @return 结果
     */
    public int insertBizApiFieldMapping(BizApiFieldMapping bizApiFieldMapping);

    /**
     * 修改接口字段引射关系
     * 
     * @param bizApiFieldMapping 接口字段引射关系
     * @return 结果
     */
    public int updateBizApiFieldMapping(BizApiFieldMapping bizApiFieldMapping);

    /**
     * 删除接口字段引射关系
     * 
     * @param mappingId 接口字段引射关系主键
     * @return 结果
     */
    public int deleteBizApiFieldMappingByMappingId(Long mappingId);

    /**
     * 批量删除接口字段引射关系
     * 
     * @param mappingIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizApiFieldMappingByMappingIds(String[] mappingIds);
}

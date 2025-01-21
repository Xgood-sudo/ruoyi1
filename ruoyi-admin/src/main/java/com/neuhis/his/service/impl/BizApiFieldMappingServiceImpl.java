package com.neuhis.his.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.BizApiFieldMappingMapper;
import com.neuhis.his.domain.BizApiFieldMapping;
import com.neuhis.his.service.IBizApiFieldMappingService;
import com.ruoyi.common.core.text.Convert;

/**
 * 接口字段引射关系Service业务层处理
 * 
 * @author zhangbin
 * @date 2024-06-13
 */
@Service
public class BizApiFieldMappingServiceImpl implements IBizApiFieldMappingService 
{
    @Autowired
    private BizApiFieldMappingMapper bizApiFieldMappingMapper;

    /**
     * 查询接口字段引射关系
     * 
     * @param mappingId 接口字段引射关系主键
     * @return 接口字段引射关系
     */
    @Override
    public BizApiFieldMapping selectBizApiFieldMappingByMappingId(Long mappingId)
    {
        return bizApiFieldMappingMapper.selectBizApiFieldMappingByMappingId(mappingId);
    }

    /**
     * 查询接口字段引射关系列表
     * 
     * @param bizApiFieldMapping 接口字段引射关系
     * @return 接口字段引射关系
     */
    @Override
    public List<BizApiFieldMapping> selectBizApiFieldMappingList(BizApiFieldMapping bizApiFieldMapping)
    {
        return bizApiFieldMappingMapper.selectBizApiFieldMappingList(bizApiFieldMapping);
    }

    /**
     * 查询接口字段引射关系列表
     *
     * @param apiCode 接口字段引射关系
     * @return 接口字段引射关系
     */
    @Override
    public List<BizApiFieldMapping> selectBizApiFieldMappingListByApiCode(String apiCode)
    {
        return bizApiFieldMappingMapper.selectBizApiFieldMappingListByApiCode(apiCode);
    }

    /**
     * 新增接口字段引射关系
     * 
     * @param bizApiFieldMapping 接口字段引射关系
     * @return 结果
     */
    @Override
    public int insertBizApiFieldMapping(BizApiFieldMapping bizApiFieldMapping)
    {
        return bizApiFieldMappingMapper.insertBizApiFieldMapping(bizApiFieldMapping);
    }

    /**
     * 修改接口字段引射关系
     * 
     * @param bizApiFieldMapping 接口字段引射关系
     * @return 结果
     */
    @Override
    public int updateBizApiFieldMapping(BizApiFieldMapping bizApiFieldMapping)
    {
        return bizApiFieldMappingMapper.updateBizApiFieldMapping(bizApiFieldMapping);
    }

    /**
     * 批量删除接口字段引射关系
     * 
     * @param mappingIds 需要删除的接口字段引射关系主键
     * @return 结果
     */
    @Override
    public int deleteBizApiFieldMappingByMappingIds(String mappingIds)
    {
        return bizApiFieldMappingMapper.deleteBizApiFieldMappingByMappingIds(Convert.toStrArray(mappingIds));
    }

    /**
     * 删除接口字段引射关系信息
     * 
     * @param mappingId 接口字段引射关系主键
     * @return 结果
     */
    @Override
    public int deleteBizApiFieldMappingByMappingId(Long mappingId)
    {
        return bizApiFieldMappingMapper.deleteBizApiFieldMappingByMappingId(mappingId);
    }
}

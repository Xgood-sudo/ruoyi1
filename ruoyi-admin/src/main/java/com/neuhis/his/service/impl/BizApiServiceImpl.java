package com.neuhis.his.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.BizApiMapper;
import com.neuhis.his.domain.BizApi;
import com.neuhis.his.service.IBizApiService;
import com.ruoyi.common.core.text.Convert;

/**
 * 接口信息Service业务层处理
 * 
 * @author zhangbin
 * @date 2024-06-13
 */
@Service
public class BizApiServiceImpl implements IBizApiService 
{
    @Autowired
    private BizApiMapper bizApiMapper;

    /**
     * 查询接口信息
     * 
     * @param apiId 接口信息主键
     * @return 接口信息
     */
    @Override
    public BizApi selectBizApiByApiId(Long apiId)
    {
        return bizApiMapper.selectBizApiByApiId(apiId);
    }

    /**
     * 查询接口信息列表
     * 
     * @param bizApi 接口信息
     * @return 接口信息
     */
    @Override
    public List<BizApi> selectBizApiList(BizApi bizApi)
    {
        return bizApiMapper.selectBizApiList(bizApi);
    }

    /**
     * 新增接口信息
     * 
     * @param bizApi 接口信息
     * @return 结果
     */
    @Override
    public int insertBizApi(BizApi bizApi)
    {
        return bizApiMapper.insertBizApi(bizApi);
    }

    /**
     * 修改接口信息
     * 
     * @param bizApi 接口信息
     * @return 结果
     */
    @Override
    public int updateBizApi(BizApi bizApi)
    {
        return bizApiMapper.updateBizApi(bizApi);
    }

    /**
     * 批量删除接口信息
     * 
     * @param apiIds 需要删除的接口信息主键
     * @return 结果
     */
    @Override
    public int deleteBizApiByApiIds(String apiIds)
    {
        return bizApiMapper.deleteBizApiByApiIds(Convert.toStrArray(apiIds));
    }

    /**
     * 删除接口信息信息
     * 
     * @param apiId 接口信息主键
     * @return 结果
     */
    @Override
    public int deleteBizApiByApiId(Long apiId)
    {
        return bizApiMapper.deleteBizApiByApiId(apiId);
    }
}

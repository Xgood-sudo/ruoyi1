package com.neuhis.his.mapper;

import java.util.List;
import com.neuhis.his.domain.BizApi;

/**
 * 接口信息Mapper接口
 * 
 * @author zhangbin
 * @date 2024-06-13
 */
public interface BizApiMapper 
{
    /**
     * 查询接口信息
     * 
     * @param apiId 接口信息主键
     * @return 接口信息
     */
    public BizApi selectBizApiByApiId(Long apiId);

    /**
     * 查询接口信息列表
     * 
     * @param bizApi 接口信息
     * @return 接口信息集合
     */
    public List<BizApi> selectBizApiList(BizApi bizApi);

    /**
     * 新增接口信息
     * 
     * @param bizApi 接口信息
     * @return 结果
     */
    public int insertBizApi(BizApi bizApi);

    /**
     * 修改接口信息
     * 
     * @param bizApi 接口信息
     * @return 结果
     */
    public int updateBizApi(BizApi bizApi);

    /**
     * 删除接口信息
     * 
     * @param apiId 接口信息主键
     * @return 结果
     */
    public int deleteBizApiByApiId(Long apiId);

    /**
     * 批量删除接口信息
     * 
     * @param apiIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizApiByApiIds(String[] apiIds);
}

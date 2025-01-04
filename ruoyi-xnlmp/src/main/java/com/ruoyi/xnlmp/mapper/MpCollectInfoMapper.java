package com.ruoyi.xnlmp.mapper;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpCollectInfo;

/**
 * 收藏信息Mapper接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface MpCollectInfoMapper 
{
    /**
     * 查询收藏信息
     * 
     * @param id 收藏信息主键
     * @return 收藏信息
     */
    public MpCollectInfo selectMpCollectInfoById(Long id);

    /**
     * 查询收藏信息列表
     * 
     * @param mpCollectInfo 收藏信息
     * @return 收藏信息集合
     */
    public List<MpCollectInfo> selectMpCollectInfoList(MpCollectInfo mpCollectInfo);

    /**
     * 新增收藏信息
     * 
     * @param mpCollectInfo 收藏信息
     * @return 结果
     */
    public int insertMpCollectInfo(MpCollectInfo mpCollectInfo);

    /**
     * 修改收藏信息
     * 
     * @param mpCollectInfo 收藏信息
     * @return 结果
     */
    public int updateMpCollectInfo(MpCollectInfo mpCollectInfo);

    /**
     * 删除收藏信息
     * 
     * @param id 收藏信息主键
     * @return 结果
     */
    public int deleteMpCollectInfoById(Long id);

    /**
     * 批量删除收藏信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMpCollectInfoByIds(String[] ids);

    int deleteMpCollectInfo(MpCollectInfo mpCollectInfo);
}

package com.ruoyi.xnlmp.mapper;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpCheckInfo;

/**
 * 核销Mapper接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface MpCheckInfoMapper 
{
    /**
     * 查询核销
     * 
     * @param id 核销主键
     * @return 核销
     */
    public MpCheckInfo selectMpCheckInfoById(Long id);

    /**
     * 查询核销列表
     * 
     * @param mpCheckInfo 核销
     * @return 核销集合
     */
    public List<MpCheckInfo> selectMpCheckInfoList(MpCheckInfo mpCheckInfo);

    /**
     * 新增核销
     * 
     * @param mpCheckInfo 核销
     * @return 结果
     */
    public int insertMpCheckInfo(MpCheckInfo mpCheckInfo);

    /**
     * 修改核销
     * 
     * @param mpCheckInfo 核销
     * @return 结果
     */
    public int updateMpCheckInfo(MpCheckInfo mpCheckInfo);

    /**
     * 删除核销
     * 
     * @param id 核销主键
     * @return 结果
     */
    public int deleteMpCheckInfoById(Long id);

    /**
     * 批量删除核销
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMpCheckInfoByIds(String[] ids);
}

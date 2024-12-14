package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpCheckInfo;

/**
 * 核销Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpCheckInfoService 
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
     * 批量删除核销
     * 
     * @param ids 需要删除的核销主键集合
     * @return 结果
     */
    public int deleteMpCheckInfoByIds(String ids);

    /**
     * 删除核销信息
     * 
     * @param id 核销主键
     * @return 结果
     */
    public int deleteMpCheckInfoById(Long id);
}

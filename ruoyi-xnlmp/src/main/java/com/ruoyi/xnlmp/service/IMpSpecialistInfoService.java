package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpSpecialistInfo;

/**
 * 专家信息Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpSpecialistInfoService 
{
    /**
     * 查询专家信息
     * 
     * @param id 专家信息主键
     * @return 专家信息
     */
    public MpSpecialistInfo selectMpSpecialistInfoById(Long id);

    /**
     * 查询专家信息列表
     * 
     * @param mpSpecialistInfo 专家信息
     * @return 专家信息集合
     */
    public List<MpSpecialistInfo> selectMpSpecialistInfoList(MpSpecialistInfo mpSpecialistInfo);

    /**
     * 新增专家信息
     * 
     * @param mpSpecialistInfo 专家信息
     * @return 结果
     */
    public int insertMpSpecialistInfo(MpSpecialistInfo mpSpecialistInfo);

    /**
     * 修改专家信息
     * 
     * @param mpSpecialistInfo 专家信息
     * @return 结果
     */
    public int updateMpSpecialistInfo(MpSpecialistInfo mpSpecialistInfo);

    /**
     * 批量删除专家信息
     * 
     * @param ids 需要删除的专家信息主键集合
     * @return 结果
     */
    public int deleteMpSpecialistInfoByIds(String ids);

    /**
     * 删除专家信息信息
     * 
     * @param id 专家信息主键
     * @return 结果
     */
    public int deleteMpSpecialistInfoById(Long id);
}

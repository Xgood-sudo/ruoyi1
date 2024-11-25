package com.ruoyi.system.service;

import com.ruoyi.system.domain.WsMngStaffMark;

import java.util.List;

/**
 * 员工评分Service接口
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
public interface IWsMngStaffMarkService 
{
    /**
     * 查询员工评分
     * 
     * @param id 员工评分主键
     * @return 员工评分
     */
    public WsMngStaffMark selectWsMngStaffMarkById(Long id);

    /**
     * 查询员工评分列表
     * 
     * @param wsMngStaffMark 员工评分
     * @return 员工评分集合
     */
    public List<WsMngStaffMark> selectWsMngStaffMarkList(WsMngStaffMark wsMngStaffMark);

    /**
     * 新增员工评分
     * 
     * @param wsMngStaffMark 员工评分
     * @return 结果
     */
    public int insertWsMngStaffMark(WsMngStaffMark wsMngStaffMark);

    /**
     * 修改员工评分
     * 
     * @param wsMngStaffMark 员工评分
     * @return 结果
     */
    public int updateWsMngStaffMark(WsMngStaffMark wsMngStaffMark);

    /**
     * 批量删除员工评分
     * 
     * @param ids 需要删除的员工评分主键集合
     * @return 结果
     */
    public int deleteWsMngStaffMarkByIds(String ids);

    /**
     * 删除员工评分信息
     * 
     * @param id 员工评分主键
     * @return 结果
     */
    public int deleteWsMngStaffMarkById(Long id);
}

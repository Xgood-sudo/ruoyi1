package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.system.domain.WsMngStaffMark;
import com.ruoyi.system.mapper.WsMngStaffMarkMapper;
import com.ruoyi.system.service.IWsMngStaffMarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 员工评分Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
@Service
public class WsMngStaffMarkServiceImpl implements IWsMngStaffMarkService
{
    @Autowired
    private WsMngStaffMarkMapper wsMngStaffMarkMapper;

    /**
     * 查询员工评分
     * 
     * @param id 员工评分主键
     * @return 员工评分
     */
    @Override
    public WsMngStaffMark selectWsMngStaffMarkById(Long id)
    {
        return wsMngStaffMarkMapper.selectWsMngStaffMarkById(id);
    }

    /**
     * 查询员工评分列表
     * 
     * @param wsMngStaffMark 员工评分
     * @return 员工评分
     */
    @Override
    public List<WsMngStaffMark> selectWsMngStaffMarkList(WsMngStaffMark wsMngStaffMark)
    {
        return wsMngStaffMarkMapper.selectWsMngStaffMarkList(wsMngStaffMark);
    }

    /**
     * 新增员工评分
     * 
     * @param wsMngStaffMark 员工评分
     * @return 结果
     */
    @Override
    public int insertWsMngStaffMark(WsMngStaffMark wsMngStaffMark)
    {
        return wsMngStaffMarkMapper.insertWsMngStaffMark(wsMngStaffMark);
    }

    /**
     * 修改员工评分
     * 
     * @param wsMngStaffMark 员工评分
     * @return 结果
     */
    @Override
    public int updateWsMngStaffMark(WsMngStaffMark wsMngStaffMark)
    {
        return wsMngStaffMarkMapper.updateWsMngStaffMark(wsMngStaffMark);
    }

    /**
     * 批量删除员工评分
     * 
     * @param ids 需要删除的员工评分主键
     * @return 结果
     */
    @Override
    public int deleteWsMngStaffMarkByIds(String ids)
    {
        return wsMngStaffMarkMapper.deleteWsMngStaffMarkByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除员工评分信息
     * 
     * @param id 员工评分主键
     * @return 结果
     */
    @Override
    public int deleteWsMngStaffMarkById(Long id)
    {
        return wsMngStaffMarkMapper.deleteWsMngStaffMarkById(id);
    }
}

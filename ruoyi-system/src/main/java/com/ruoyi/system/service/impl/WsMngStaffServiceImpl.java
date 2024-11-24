package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.system.domain.WsMngStaff;
import com.ruoyi.system.mapper.WsMngStaffMapper;
import com.ruoyi.system.service.IWsMngStaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 员工Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
@Service
public class WsMngStaffServiceImpl implements IWsMngStaffService
{
    @Autowired
    private WsMngStaffMapper wsMngStaffMapper;

    /**
     * 查询员工
     * 
     * @param id 员工主键
     * @return 员工
     */
    @Override
    public WsMngStaff selectWsMngStaffById(Long id)
    {
        return wsMngStaffMapper.selectWsMngStaffById(id);
    }

    /**
     * 查询员工列表
     * 
     * @param wsMngStaff 员工
     * @return 员工
     */
    @Override
    public List<WsMngStaff> selectWsMngStaffList(WsMngStaff wsMngStaff)
    {
        return wsMngStaffMapper.selectWsMngStaffList(wsMngStaff);
    }

    /**
     * 新增员工
     * 
     * @param wsMngStaff 员工
     * @return 结果
     */
    @Override
    public int insertWsMngStaff(WsMngStaff wsMngStaff)
    {
        return wsMngStaffMapper.insertWsMngStaff(wsMngStaff);
    }

    /**
     * 修改员工
     * 
     * @param wsMngStaff 员工
     * @return 结果
     */
    @Override
    public int updateWsMngStaff(WsMngStaff wsMngStaff)
    {
        return wsMngStaffMapper.updateWsMngStaff(wsMngStaff);
    }

    /**
     * 批量删除员工
     * 
     * @param ids 需要删除的员工主键
     * @return 结果
     */
    @Override
    public int deleteWsMngStaffByIds(String ids)
    {
        return wsMngStaffMapper.deleteWsMngStaffByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除员工信息
     * 
     * @param id 员工主键
     * @return 结果
     */
    @Override
    public int deleteWsMngStaffById(Long id)
    {
        return wsMngStaffMapper.deleteWsMngStaffById(id);
    }
}

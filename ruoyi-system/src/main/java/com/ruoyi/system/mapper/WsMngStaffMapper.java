package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.WsMngStaff;

import java.util.List;

/**
 * 员工Mapper接口
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
public interface WsMngStaffMapper 
{
    /**
     * 查询员工
     * 
     * @param id 员工主键
     * @return 员工
     */
    public WsMngStaff selectWsMngStaffById(Long id);

    /**
     * 查询员工列表
     * 
     * @param wsMngStaff 员工
     * @return 员工集合
     */
    public List<WsMngStaff> selectWsMngStaffList(WsMngStaff wsMngStaff);

    /**
     * 新增员工
     * 
     * @param wsMngStaff 员工
     * @return 结果
     */
    public int insertWsMngStaff(WsMngStaff wsMngStaff);

    /**
     * 修改员工
     * 
     * @param wsMngStaff 员工
     * @return 结果
     */
    public int updateWsMngStaff(WsMngStaff wsMngStaff);

    /**
     * 删除员工
     * 
     * @param id 员工主键
     * @return 结果
     */
    public int deleteWsMngStaffById(Long id);

    /**
     * 批量删除员工
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWsMngStaffByIds(String[] ids);
}

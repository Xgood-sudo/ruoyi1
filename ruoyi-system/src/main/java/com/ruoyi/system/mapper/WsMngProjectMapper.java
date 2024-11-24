package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.WsMngProject;

import java.util.List;

/**
 * 给排水项目Mapper接口
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
public interface WsMngProjectMapper 
{
    /**
     * 查询给排水项目
     * 
     * @param id 给排水项目主键
     * @return 给排水项目
     */
    public WsMngProject selectWsMngProjectById(Long id);

    /**
     * 普通员工按照项目成员过滤
     *cdk
     * @param userId
     * @return 给排水项目
     */
    public List<WsMngProject> selectWsMngProjectListByUserId(Long userId);

    /**
     * 质检员按照项目成员过滤
     *cdk
     * @param userId
     * @return 给排水项目
     */
    public List<WsMngProject> selectWsMngProjectListByInspectorId(Long userId);

    /**
     * 管理员查询给排水项目列表
     * cdk
     * @param wsMngProject 给排水项目
     * @return 给排水项目集合
     */
    public List<WsMngProject> selectWsMngProjectList(WsMngProject wsMngProject);

    /**
     * 新增给排水项目
     * 
     * @param wsMngProject 给排水项目
     * @return 结果
     */
    public int insertWsMngProject(WsMngProject wsMngProject);

    /**
     * 修改给排水项目
     * 
     * @param wsMngProject 给排水项目
     * @return 结果
     */
    public int updateWsMngProject(WsMngProject wsMngProject);

    /**
     * 删除给排水项目
     * 
     * @param id 给排水项目主键
     * @return 结果
     */
    public int deleteWsMngProjectById(Long id);

    /**
     * 批量删除给排水项目
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWsMngProjectByIds(String[] ids);
}

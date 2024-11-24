package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.system.domain.WsMngProject;
import com.ruoyi.system.mapper.WsMngProjectMapper;
import com.ruoyi.system.service.IWsMngProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 给排水项目Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
@Service
public class WsMngProjectServiceImpl implements IWsMngProjectService
{
    @Autowired
    private WsMngProjectMapper wsMngProjectMapper;

    /**
     * 查询给排水项目
     * 
     * @param id 给排水项目主键
     * @return 给排水项目
     */
    @Override
    public WsMngProject selectWsMngProjectById(Long id)
    {
        return wsMngProjectMapper.selectWsMngProjectById(id);
    }

    /**
     * 查询给排水项目列表
     * 
     * @param wsMngProject 给排水项目
     * @return 给排水项目
     */
    @Override
    public List<WsMngProject> selectWsMngProjectList(WsMngProject wsMngProject)
    {
        return wsMngProjectMapper.selectWsMngProjectList(wsMngProject);
    }

    /**
     * 新增给排水项目
     * 
     * @param wsMngProject 给排水项目
     * @return 结果
     */
    @Override
    public int insertWsMngProject(WsMngProject wsMngProject)
    {
        return wsMngProjectMapper.insertWsMngProject(wsMngProject);
    }

    /**
     * 修改给排水项目
     * 
     * @param wsMngProject 给排水项目
     * @return 结果
     */
    @Override
    public int updateWsMngProject(WsMngProject wsMngProject)
    {
        return wsMngProjectMapper.updateWsMngProject(wsMngProject);
    }

    /**
     * 批量删除给排水项目
     * 
     * @param ids 需要删除的给排水项目主键
     * @return 结果
     */
    @Override
    public int deleteWsMngProjectByIds(String ids)
    {
        return wsMngProjectMapper.deleteWsMngProjectByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除给排水项目信息
     * 
     * @param id 给排水项目主键
     * @return 结果
     */
    @Override
    public int deleteWsMngProjectById(Long id)
    {
        return wsMngProjectMapper.deleteWsMngProjectById(id);
    }
}

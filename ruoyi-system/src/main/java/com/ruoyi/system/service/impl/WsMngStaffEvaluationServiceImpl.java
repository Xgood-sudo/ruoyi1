package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.system.domain.WsMngStaffEvaluation;
import com.ruoyi.system.mapper.WsMngStaffEvaluationMapper;
import com.ruoyi.system.service.IWsMngStaffEvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 员工周期评估Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
@Service
public class WsMngStaffEvaluationServiceImpl implements IWsMngStaffEvaluationService
{
    @Autowired
    private WsMngStaffEvaluationMapper wsMngStaffEvaluationMapper;

    /**
     * 查询员工周期评估
     * 
     * @param id 员工周期评估主键
     * @return 员工周期评估
     */
    @Override
    public WsMngStaffEvaluation selectWsMngStaffEvaluationById(Long id)
    {
        return wsMngStaffEvaluationMapper.selectWsMngStaffEvaluationById(id);
    }

    /**
     * 查询员工周期评估列表
     * 
     * @param wsMngStaffEvaluation 员工周期评估
     * @return 员工周期评估
     */
    @Override
    public List<WsMngStaffEvaluation> selectWsMngStaffEvaluationList(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        return wsMngStaffEvaluationMapper.selectWsMngStaffEvaluationList(wsMngStaffEvaluation);
    }

    /**
     * 新增员工周期评估
     * 
     * @param wsMngStaffEvaluation 员工周期评估
     * @return 结果
     */
    @Override
    public int insertWsMngStaffEvaluation(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        return wsMngStaffEvaluationMapper.insertWsMngStaffEvaluation(wsMngStaffEvaluation);
    }

    /**
     * 修改员工周期评估
     * 
     * @param wsMngStaffEvaluation 员工周期评估
     * @return 结果
     */
    @Override
    public int updateWsMngStaffEvaluation(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        return wsMngStaffEvaluationMapper.updateWsMngStaffEvaluation(wsMngStaffEvaluation);
    }

    /**
     * 批量删除员工周期评估
     * 
     * @param ids 需要删除的员工周期评估主键
     * @return 结果
     */
    @Override
    public int deleteWsMngStaffEvaluationByIds(String ids)
    {
        return wsMngStaffEvaluationMapper.deleteWsMngStaffEvaluationByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除员工周期评估信息
     * 
     * @param id 员工周期评估主键
     * @return 结果
     */
    @Override
    public int deleteWsMngStaffEvaluationById(Long id)
    {
        return wsMngStaffEvaluationMapper.deleteWsMngStaffEvaluationById(id);
    }
}

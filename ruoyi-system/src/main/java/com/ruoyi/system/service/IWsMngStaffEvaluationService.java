package com.ruoyi.system.service;

import com.ruoyi.system.domain.WsMngStaffEvaluation;

import java.util.List;

/**
 * 员工周期评估Service接口
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
public interface IWsMngStaffEvaluationService 
{
    /**
     * 查询员工周期评估
     * 
     * @param id 员工周期评估主键
     * @return 员工周期评估
     */
    public WsMngStaffEvaluation selectWsMngStaffEvaluationById(Long id);

    /**
     * 查询员工周期评估列表
     * 
     * @param wsMngStaffEvaluation 员工周期评估
     * @return 员工周期评估集合
     */
    public List<WsMngStaffEvaluation> selectWsMngStaffEvaluationList(WsMngStaffEvaluation wsMngStaffEvaluation);

    /**
     * 新增员工周期评估
     * 
     * @param wsMngStaffEvaluation 员工周期评估
     * @return 结果
     */
    public int insertWsMngStaffEvaluation(WsMngStaffEvaluation wsMngStaffEvaluation);

    /**
     * 修改员工周期评估
     * 
     * @param wsMngStaffEvaluation 员工周期评估
     * @return 结果
     */
    public int updateWsMngStaffEvaluation(WsMngStaffEvaluation wsMngStaffEvaluation);

    /**
     * 批量删除员工周期评估
     * 
     * @param ids 需要删除的员工周期评估主键集合
     * @return 结果
     */
    public int deleteWsMngStaffEvaluationByIds(String ids);

    /**
     * 删除员工周期评估信息
     * 
     * @param id 员工周期评估主键
     * @return 结果
     */
    public int deleteWsMngStaffEvaluationById(Long id);
}

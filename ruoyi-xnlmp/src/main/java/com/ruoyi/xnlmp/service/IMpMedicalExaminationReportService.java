package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpMedicalExaminationReport;
import com.ruoyi.xnlmp.domain.vo.MedicalExaminationReportVO;

/**
 * 会员体检报告Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpMedicalExaminationReportService 
{
    /**
     * 查询会员体检报告
     * 
     * @param id 会员体检报告主键
     * @return 会员体检报告
     */
    public MpMedicalExaminationReport selectMpMedicalExaminationReportById(Long id);

    /**
     * 查询会员体检报告列表
     * 
     * @param mpMedicalExaminationReport 会员体检报告
     * @return 会员体检报告集合
     */
    public List<MedicalExaminationReportVO> selectMpMedicalExaminationReportList(MpMedicalExaminationReport mpMedicalExaminationReport);

    /**
     * 新增会员体检报告
     * 
     * @param mpMedicalExaminationReport 会员体检报告
     * @return 结果
     */
    public int insertMpMedicalExaminationReport(MpMedicalExaminationReport mpMedicalExaminationReport);

    /**
     * 修改会员体检报告
     * 
     * @param mpMedicalExaminationReport 会员体检报告
     * @return 结果
     */
    public int updateMpMedicalExaminationReport(MpMedicalExaminationReport mpMedicalExaminationReport);

    /**
     * 批量删除会员体检报告
     * 
     * @param ids 需要删除的会员体检报告主键集合
     * @return 结果
     */
    public int deleteMpMedicalExaminationReportByIds(String ids);

    /**
     * 删除会员体检报告信息
     * 
     * @param id 会员体检报告主键
     * @return 结果
     */
    public int deleteMpMedicalExaminationReportById(Long id);
}

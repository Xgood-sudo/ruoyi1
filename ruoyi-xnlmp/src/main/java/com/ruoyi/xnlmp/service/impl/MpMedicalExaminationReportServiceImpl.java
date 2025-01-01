package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.xnlmp.domain.vo.MedicalExaminationReportVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpMedicalExaminationReportMapper;
import com.ruoyi.xnlmp.domain.MpMedicalExaminationReport;
import com.ruoyi.xnlmp.service.IMpMedicalExaminationReportService;
import com.ruoyi.common.core.text.Convert;

/**
 * 会员体检报告Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpMedicalExaminationReportServiceImpl implements IMpMedicalExaminationReportService 
{
    @Autowired
    private MpMedicalExaminationReportMapper mpMedicalExaminationReportMapper;

    /**
     * 查询会员体检报告
     * 
     * @param id 会员体检报告主键
     * @return 会员体检报告
     */
    @Override
    public MpMedicalExaminationReport selectMpMedicalExaminationReportById(Long id)
    {
        return mpMedicalExaminationReportMapper.selectMpMedicalExaminationReportById(id);
    }

    /**
     * 查询会员体检报告列表
     * 
     * @param mpMedicalExaminationReport 会员体检报告
     * @return 会员体检报告
     */
    @Override
    public List<MedicalExaminationReportVO> selectMpMedicalExaminationReportList(MpMedicalExaminationReport mpMedicalExaminationReport)
    {
        return mpMedicalExaminationReportMapper.selectMpMedicalExaminationReportList(mpMedicalExaminationReport);
    }

    /**
     * 新增会员体检报告
     * 
     * @param mpMedicalExaminationReport 会员体检报告
     * @return 结果
     */
    @Override
    public int insertMpMedicalExaminationReport(MpMedicalExaminationReport mpMedicalExaminationReport)
    {
        mpMedicalExaminationReport.setCreateTime(DateUtils.getNowDate());
        return mpMedicalExaminationReportMapper.insertMpMedicalExaminationReport(mpMedicalExaminationReport);
    }

    /**
     * 修改会员体检报告
     * 
     * @param mpMedicalExaminationReport 会员体检报告
     * @return 结果
     */
    @Override
    public int updateMpMedicalExaminationReport(MpMedicalExaminationReport mpMedicalExaminationReport)
    {
        mpMedicalExaminationReport.setUpdateTime(DateUtils.getNowDate());
        return mpMedicalExaminationReportMapper.updateMpMedicalExaminationReport(mpMedicalExaminationReport);
    }

    /**
     * 批量删除会员体检报告
     * 
     * @param ids 需要删除的会员体检报告主键
     * @return 结果
     */
    @Override
    public int deleteMpMedicalExaminationReportByIds(String ids)
    {
        return mpMedicalExaminationReportMapper.deleteMpMedicalExaminationReportByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除会员体检报告信息
     * 
     * @param id 会员体检报告主键
     * @return 结果
     */
    @Override
    public int deleteMpMedicalExaminationReportById(Long id)
    {
        return mpMedicalExaminationReportMapper.deleteMpMedicalExaminationReportById(id);
    }
}

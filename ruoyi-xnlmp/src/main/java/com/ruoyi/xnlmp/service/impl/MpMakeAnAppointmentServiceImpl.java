package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpMakeAnAppointmentMapper;
import com.ruoyi.xnlmp.domain.MpMakeAnAppointment;
import com.ruoyi.xnlmp.service.IMpMakeAnAppointmentService;
import com.ruoyi.common.core.text.Convert;

/**
 * 预约信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpMakeAnAppointmentServiceImpl implements IMpMakeAnAppointmentService 
{
    @Autowired
    private MpMakeAnAppointmentMapper mpMakeAnAppointmentMapper;

    /**
     * 查询预约信息
     * 
     * @param id 预约信息主键
     * @return 预约信息
     */
    @Override
    public MpMakeAnAppointment selectMpMakeAnAppointmentById(Long id)
    {
        return mpMakeAnAppointmentMapper.selectMpMakeAnAppointmentById(id);
    }

    /**
     * 查询预约信息列表
     * 
     * @param mpMakeAnAppointment 预约信息
     * @return 预约信息
     */
    @Override
    public List<MpMakeAnAppointment> selectMpMakeAnAppointmentList(MpMakeAnAppointment mpMakeAnAppointment)
    {
        return mpMakeAnAppointmentMapper.selectMpMakeAnAppointmentList(mpMakeAnAppointment);
    }

    /**
     * 新增预约信息
     * 
     * @param mpMakeAnAppointment 预约信息
     * @return 结果
     */
    @Override
    public int insertMpMakeAnAppointment(MpMakeAnAppointment mpMakeAnAppointment)
    {
        mpMakeAnAppointment.setCreateTime(DateUtils.getNowDate());
        return mpMakeAnAppointmentMapper.insertMpMakeAnAppointment(mpMakeAnAppointment);
    }

    /**
     * 修改预约信息
     * 
     * @param mpMakeAnAppointment 预约信息
     * @return 结果
     */
    @Override
    public int updateMpMakeAnAppointment(MpMakeAnAppointment mpMakeAnAppointment)
    {
        mpMakeAnAppointment.setUpdateTime(DateUtils.getNowDate());
        return mpMakeAnAppointmentMapper.updateMpMakeAnAppointment(mpMakeAnAppointment);
    }

    /**
     * 批量删除预约信息
     * 
     * @param ids 需要删除的预约信息主键
     * @return 结果
     */
    @Override
    public int deleteMpMakeAnAppointmentByIds(String ids)
    {
        return mpMakeAnAppointmentMapper.deleteMpMakeAnAppointmentByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除预约信息信息
     * 
     * @param id 预约信息主键
     * @return 结果
     */
    @Override
    public int deleteMpMakeAnAppointmentById(Long id)
    {
        return mpMakeAnAppointmentMapper.deleteMpMakeAnAppointmentById(id);
    }
}

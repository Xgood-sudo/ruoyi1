package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpMakeAnAppointment;

/**
 * 预约信息Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpMakeAnAppointmentService 
{
    /**
     * 查询预约信息
     * 
     * @param id 预约信息主键
     * @return 预约信息
     */
    public MpMakeAnAppointment selectMpMakeAnAppointmentById(Long id);

    /**
     * 查询预约信息列表
     * 
     * @param mpMakeAnAppointment 预约信息
     * @return 预约信息集合
     */
    public List<MpMakeAnAppointment> selectMpMakeAnAppointmentList(MpMakeAnAppointment mpMakeAnAppointment);

    /**
     * 新增预约信息
     * 
     * @param mpMakeAnAppointment 预约信息
     * @return 结果
     */
    public int insertMpMakeAnAppointment(MpMakeAnAppointment mpMakeAnAppointment);

    /**
     * 修改预约信息
     * 
     * @param mpMakeAnAppointment 预约信息
     * @return 结果
     */
    public int updateMpMakeAnAppointment(MpMakeAnAppointment mpMakeAnAppointment);

    /**
     * 批量删除预约信息
     * 
     * @param ids 需要删除的预约信息主键集合
     * @return 结果
     */
    public int deleteMpMakeAnAppointmentByIds(String ids);

    /**
     * 删除预约信息信息
     * 
     * @param id 预约信息主键
     * @return 结果
     */
    public int deleteMpMakeAnAppointmentById(Long id);
}

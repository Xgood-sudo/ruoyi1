package com.neuhis.his.service.impl.winlis;

import java.util.List;

import com.neuhis.his.domain.entity.winlis.LasRtResult;
import com.neuhis.his.mapper.winlis.LasRtResultMapper;
import com.neuhis.his.service.winlis.ILasRtResultService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;

/**
 * 常规检验结果Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-03-05
 */
@Service
@DataSource(value = DataSourceType.WINLIS)
public class LasRtResultServiceImpl implements ILasRtResultService
{
    @Autowired
    private LasRtResultMapper lasRtResultMapper;

    /**
     * 查询常规检验结果
     * 
     * @param testdate 常规检验结果主键
     * @return 常规检验结果
     */
    @Override
    public LasRtResult selectLasRtResultByTestdate(String testdate)
    {
        return lasRtResultMapper.selectLasRtResultByTestdate(testdate);
    }

    /**
     * 查询常规检验结果列表
     * 
     * @param lasRtResult 常规检验结果
     * @return 常规检验结果
     */
    @Override
    public List<LasRtResult> selectLasRtResultList(LasRtResult lasRtResult)
    {
        return lasRtResultMapper.selectLasRtResultList(lasRtResult);
    }

    /**
     * 新增常规检验结果
     * 
     * @param lasRtResult 常规检验结果
     * @return 结果
     */
    @Override
    public int insertLasRtResult(LasRtResult lasRtResult)
    {
        return lasRtResultMapper.insertLasRtResult(lasRtResult);
    }

    /**
     * 修改常规检验结果
     * 
     * @param lasRtResult 常规检验结果
     * @return 结果
     */
    @Override
    public int updateLasRtResult(LasRtResult lasRtResult)
    {
        return lasRtResultMapper.updateLasRtResult(lasRtResult);
    }

    /**
     * 批量删除常规检验结果
     * 
     * @param testdates 需要删除的常规检验结果主键
     * @return 结果
     */
    @Override
    public int deleteLasRtResultByTestdates(String testdates)
    {
        return lasRtResultMapper.deleteLasRtResultByTestdates(Convert.toStrArray(testdates));
    }

    /**
     * 删除常规检验结果信息
     * 
     * @param testdate 常规检验结果主键
     * @return 结果
     */
    @Override
    public int deleteLasRtResultByTestdate(String testdate)
    {
        return lasRtResultMapper.deleteLasRtResultByTestdate(testdate);
    }
}

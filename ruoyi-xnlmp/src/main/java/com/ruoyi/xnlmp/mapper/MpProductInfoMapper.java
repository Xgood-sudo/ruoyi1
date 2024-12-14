package com.ruoyi.xnlmp.mapper;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpProductInfo;

/**
 * 产品信息Mapper接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface MpProductInfoMapper 
{
    /**
     * 查询产品信息
     * 
     * @param id 产品信息主键
     * @return 产品信息
     */
    public MpProductInfo selectMpProductInfoById(Long id);

    /**
     * 查询产品信息列表
     * 
     * @param mpProductInfo 产品信息
     * @return 产品信息集合
     */
    public List<MpProductInfo> selectMpProductInfoList(MpProductInfo mpProductInfo);

    /**
     * 新增产品信息
     * 
     * @param mpProductInfo 产品信息
     * @return 结果
     */
    public int insertMpProductInfo(MpProductInfo mpProductInfo);

    /**
     * 修改产品信息
     * 
     * @param mpProductInfo 产品信息
     * @return 结果
     */
    public int updateMpProductInfo(MpProductInfo mpProductInfo);

    /**
     * 删除产品信息
     * 
     * @param id 产品信息主键
     * @return 结果
     */
    public int deleteMpProductInfoById(Long id);

    /**
     * 批量删除产品信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMpProductInfoByIds(String[] ids);
}

package com.neuhis.his.service;

import java.util.List;
import com.neuhis.his.domain.entity.BizDict;

/**
 * 字典数据Service接口
 * 
 * @author zhangbin
 * @date 2023-11-29
 */
public interface IBizDictService 
{
    /**
     * 查询字典数据
     * 
     * @param dictCode 字典数据主键
     * @return 字典数据
     */
    public BizDict selectBizDictByDictCode(Long dictCode);

    /**
     * 查询字典数据
     *
     * @param dictType
     * @return 字典数据
     */
    public String getExt1(String dictType, String dictValue);

    /**
     * 查询字典数据
     *
     * @param dictType
     * @return 字典数据
     */
    public String selectExt2(String dictType, String dictValue);

    /**
     * 查询字典数据列表
     * 
     * @param bizDict 字典数据
     * @return 字典数据集合
     */
    public List<BizDict> selectBizDictList(BizDict bizDict);

    /**
     * 新增字典数据
     * 
     * @param bizDict 字典数据
     * @return 结果
     */
    public int insertBizDict(BizDict bizDict);

    /**
     * 修改字典数据
     * 
     * @param bizDict 字典数据
     * @return 结果
     */
    public int updateBizDict(BizDict bizDict);

    /**
     * 批量删除字典数据
     * 
     * @param dictCodes 需要删除的字典数据主键集合
     * @return 结果
     */
    public int deleteBizDictByDictCodes(String dictCodes);

    /**
     * 删除字典数据信息
     * 
     * @param dictCode 字典数据主键
     * @return 结果
     */
    public int deleteBizDictByDictCode(Long dictCode);
}

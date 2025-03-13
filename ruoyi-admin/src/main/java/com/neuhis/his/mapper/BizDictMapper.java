package com.neuhis.his.mapper;

import java.util.List;
import com.neuhis.his.domain.entity.BizDict;

/**
 * 字典数据Mapper接口
 * 
 * @author zhangbin
 * @date 2023-11-29
 */
public interface BizDictMapper 
{
    /**
     * 查询字典数据
     * 
     * @param dictCode 字典数据主键
     * @return 字典数据
     */
    public BizDict selectBizDictByDictCode(Long dictCode);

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
     * 删除字典数据
     * 
     * @param dictCode 字典数据主键
     * @return 结果
     */
    public int deleteBizDictByDictCode(Long dictCode);

    /**
     * 批量删除字典数据
     * 
     * @param dictCodes 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizDictByDictCodes(String[] dictCodes);
}

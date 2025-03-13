package com.neuhis.his.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.BizDictMapper;
import com.neuhis.his.domain.entity.BizDict;
import com.neuhis.his.service.IBizDictService;
import com.ruoyi.common.core.text.Convert;

/**
 * 字典数据Service业务层处理
 * 
 * @author zhangbin
 * @date 2023-11-29
 */
@Service
public class BizDictServiceImpl implements IBizDictService 
{
    @Autowired
    private BizDictMapper bizDictMapper;

    /**
     * 查询字典数据
     * 
     * @param dictCode 字典数据主键
     * @return 字典数据
     */
    @Override
    public BizDict selectBizDictByDictCode(Long dictCode)
    {
        return bizDictMapper.selectBizDictByDictCode(dictCode);
    }

    /**
     * 查询字典数据
     *
     * @param dictType
     * @return 字典数据
     */
    public String getExt1(String dictType, String dictValue){
        String strRtn="";
        BizDict bizDictParam = new BizDict();
        bizDictParam.setDictType(dictType);
        bizDictParam.setDictValue(dictValue);
        List<BizDict> bizDicts = bizDictMapper.selectBizDictList(bizDictParam);
        if(bizDicts!=null&&bizDicts.size()>0){
            strRtn=bizDicts.get(0).getExt1();
        }
        return strRtn;
    }

    /**
     * 查询字典数据
     *
     * @param dictType
     * @return 字典数据
     */
    public String selectExt2(String dictType, String dictValue){
        String strRtn="";
        BizDict bizDictParam = new BizDict();
        bizDictParam.setDictType(dictType);
        bizDictParam.setDictValue(dictValue);
        List<BizDict> bizDicts = bizDictMapper.selectBizDictList(bizDictParam);
        if(bizDicts!=null&&bizDicts.size()>0){
            strRtn=bizDicts.get(0).getExt2();
        }
        return strRtn;
    }

    /**
     * 查询字典数据列表
     * 
     * @param bizDict 字典数据
     * @return 字典数据
     */
    @Override
    public List<BizDict> selectBizDictList(BizDict bizDict)
    {
        return bizDictMapper.selectBizDictList(bizDict);
    }

    /**
     * 新增字典数据
     * 
     * @param bizDict 字典数据
     * @return 结果
     */
    @Override
    public int insertBizDict(BizDict bizDict)
    {
        bizDict.setCreateTime(DateUtils.getNowDate());
        return bizDictMapper.insertBizDict(bizDict);
    }

    /**
     * 修改字典数据
     * 
     * @param bizDict 字典数据
     * @return 结果
     */
    @Override
    public int updateBizDict(BizDict bizDict)
    {
        bizDict.setUpdateTime(DateUtils.getNowDate());
        return bizDictMapper.updateBizDict(bizDict);
    }

    /**
     * 批量删除字典数据
     * 
     * @param dictCodes 需要删除的字典数据主键
     * @return 结果
     */
    @Override
    public int deleteBizDictByDictCodes(String dictCodes)
    {
        return bizDictMapper.deleteBizDictByDictCodes(Convert.toStrArray(dictCodes));
    }

    /**
     * 删除字典数据信息
     * 
     * @param dictCode 字典数据主键
     * @return 结果
     */
    @Override
    public int deleteBizDictByDictCode(Long dictCode)
    {
        return bizDictMapper.deleteBizDictByDictCode(dictCode);
    }
}

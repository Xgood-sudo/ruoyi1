package com.neuhis.his.service;

import java.io.File;
import java.util.List;
import com.neuhis.his.domain.entity.BizProcedure;

/**
 * 存储过程Service接口
 * 
 * @author zhangbin
 * @date 2023-08-23
 */
public interface IBizProcedureService 
{
    /**
     * 查询存储过程
     * 
     * @param id 存储过程主键
     * @return 存储过程
     */
    public BizProcedure selectBizProcedureById(Long id);

    /**
     * 查询存储过程列表
     * 
     * @param bizProcedure 存储过程
     * @return 存储过程集合
     */
    public List<BizProcedure> selectBizProcedureList(BizProcedure bizProcedure);

    /**
     * 新增存储过程
     * 
     * @param bizProcedure 存储过程
     * @return 结果
     */
    public int insertBizProcedure(BizProcedure bizProcedure);

    /**
     * 修改存储过程
     * 
     * @param bizProcedure 存储过程
     * @return 结果
     */
    public int updateBizProcedure(BizProcedure bizProcedure);

    /**
     * 批量删除存储过程
     * 
     * @param ids 需要删除的存储过程主键集合
     * @return 结果
     */
    public int deleteBizProcedureByIds(String ids);

    /**
     * 删除存储过程信息
     * 
     * @param id 存储过程主键
     * @return 结果
     */
    public int deleteBizProcedureById(Long id);

    public void runProcedure(BizProcedure bizProcedureParam);

    public String runProcedureV2(BizProcedure bizProcedureParam);

    /**
     * 执行脚本
     * @param scriptFile
     * @return
     */
    public boolean runScript(File scriptFile);
}

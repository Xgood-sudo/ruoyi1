package com.ruoyi.xnlmp.mapper;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpFile;

/**
 * 文件Mapper接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface MpFileMapper 
{
    /**
     * 查询文件
     * 
     * @param id 文件主键
     * @return 文件
     */
    public MpFile selectMpFileById(Long id);

    /**
     * 查询文件列表
     * 
     * @param mpFile 文件
     * @return 文件集合
     */
    public List<MpFile> selectMpFileList(MpFile mpFile);

    /**
     * 新增文件
     * 
     * @param mpFile 文件
     * @return 结果
     */
    public int insertMpFile(MpFile mpFile);

    /**
     * 修改文件
     * 
     * @param mpFile 文件
     * @return 结果
     */
    public int updateMpFile(MpFile mpFile);

    /**
     * 删除文件
     * 
     * @param id 文件主键
     * @return 结果
     */
    public int deleteMpFileById(Long id);

    int deleteMpFileByBizId(Long id);

    /**
     * 批量删除文件
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMpFileByIds(String[] ids);
}

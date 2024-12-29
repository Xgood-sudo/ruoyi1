package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import java.util.Objects;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.xnlmp.domain.MpProductInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpFileMapper;
import com.ruoyi.xnlmp.domain.MpFile;
import com.ruoyi.xnlmp.service.IMpFileService;
import com.ruoyi.common.core.text.Convert;

/**
 * 文件Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpFileServiceImpl implements IMpFileService 
{
    @Autowired
    private MpFileMapper mpFileMapper;

    /**
     * 查询文件
     * 
     * @param id 文件主键
     * @return 文件
     */
    @Override
    public MpFile selectMpFileById(Long id)
    {
        return mpFileMapper.selectMpFileById(id);
    }

    /**
     * 查询文件列表
     * 
     * @param mpFile 文件
     * @return 文件
     */
    @Override
    public List<MpFile> selectMpFileList(MpFile mpFile)
    {
        return mpFileMapper.selectMpFileList(mpFile);
    }

    /**
     * 新增文件
     * 
     * @param mpFile 文件
     * @return 结果
     */
    @Override
    public int insertMpFile(MpFile mpFile)
    {
        mpFile.setCreateTime(DateUtils.getNowDate());
        return mpFileMapper.insertMpFile(mpFile);
    }

    /**
     * 修改文件
     * 
     * @param mpFile 文件
     * @return 结果
     */
    @Override
    public int updateMpFile(MpFile mpFile)
    {
        mpFile.setUpdateTime(DateUtils.getNowDate());
        return mpFileMapper.updateMpFile(mpFile);
    }

    /**
     * 批量删除文件
     * 
     * @param ids 需要删除的文件主键
     * @return 结果
     */
    @Override
    public int deleteMpFileByIds(String ids)
    {
        return mpFileMapper.deleteMpFileByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除文件信息
     * 
     * @param id 文件主键
     * @return 结果
     */
    @Override
    public int deleteMpFileById(Long id)
    {
        return mpFileMapper.deleteMpFileById(id);
    }

    @Override
    public int deleteMpFileByBizId(Long id)
    {
        return mpFileMapper.deleteMpFileByBizId(id);
    }

    @Override
    public void insertMpFiles(MpProductInfo mpProductInfo) {
        List<MpFile> files = mpProductInfo.getFiles();
        if (Objects.nonNull(files) && files.size() > 0){
            for (MpFile file : files) {
                file.setBizId(mpProductInfo.getId());
                insertMpFile(file);
            }
        }
    }
}

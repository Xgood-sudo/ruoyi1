package com.neuhis.his.mapper.winlis;

import com.neuhis.his.domain.entity.winlis.LasRolPerson;

import java.util.List;

/**
 * 人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.Mapper接口
 * 
 * @author ruoyi
 * @date 2025-03-06
 */
public interface LasRolPersonMapper 
{
    /**
     * 查询人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.
     * 
     * @param personid 人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.主键
     * @return 人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.
     */
    LasRolPerson selectLasRolPersonByPersonid(String personid);

    /**
     * 查询人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.列表
     * 
     * @param lasRolPerson 人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.
     * @return 人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.集合
     */
    List<LasRolPerson> selectLasRolPersonList(LasRolPerson lasRolPerson);

    /**
     * 新增人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.
     * 
     * @param lasRolPerson 人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.
     * @return 结果
     */
    int insertLasRolPerson(LasRolPerson lasRolPerson);

    /**
     * 修改人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.
     * 
     * @param lasRolPerson 人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.
     * @return 结果
     */
    int updateLasRolPerson(LasRolPerson lasRolPerson);

    /**
     * 删除人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.
     * 
     * @param personid 人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.主键
     * @return 结果
     */
    int deleteLasRolPersonByPersonid(String personid);

    /**
     * 批量删除人员管理
  包含人员基本信息,角色,可登录小组,签名,密码等信息.
     * 
     * @param personids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteLasRolPersonByPersonids(String[] personids);
}

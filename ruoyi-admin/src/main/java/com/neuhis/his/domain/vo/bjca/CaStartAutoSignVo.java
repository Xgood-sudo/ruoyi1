package com.neuhis.his.domain.vo.bjca;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * 描述信息
 *
 * @author dazer
 * @date 2025/3/4 15:44
 **/
@Getter
@Setter
@NoArgsConstructor
public class CaStartAutoSignVo implements Serializable {
    /**
     * 待签任务 ID
     */
    private String signDataId;
}

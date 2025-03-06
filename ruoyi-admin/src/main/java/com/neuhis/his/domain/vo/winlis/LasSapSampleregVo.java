package com.neuhis.his.domain.vo.winlis;

import com.neuhis.his.domain.entity.winlis.LasRtResult;
import com.neuhis.his.domain.entity.winlis.LasSapSamplereg;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * 常规检验登记表Vo
 *
 * @author dazer
 * @date 2025/3/5 19:21
 **/
@Getter
@Setter
@NoArgsConstructor
public class LasSapSampleregVo extends LasSapSamplereg {
    /**
     * CA唯一码，实际是身份证
     */
    private String cacardid;
    private List<LasRtResult> rtResultList = new ArrayList<>();
}

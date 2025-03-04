package com.neuhis.his.domain.vo.bjca;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.util.ClassUtils;

/**
 * 描述信息
 *
 * @author dazer
 * @date 2025/3/4 15:29
 **/
@Getter
@Setter
@NoArgsConstructor
public class BjCaResult<T> {
    private Long status;
    private String message;
    private T data;

    public boolean isSuccess() {
        return status != null && status == 200;
    }
}

package com.swftcoin.swap.domain.model.black;

import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.Date;

@Data
@Slf4j
public class BlackDo {

    private Long id;

    private String coinCode;

    private String content;

    private String type;

    private Date addTime;

    private String tag;

    private String detail;

    private String addType;

    private String isIntercept;

    private Date createTime;

    private Date updateTime;

    public BlackDo(String content, String type, String isIntercept) {
        this.content = content;
        this.type = type;
        this.isIntercept = isIntercept;
    }

    public BlackDo(String content) {
        this.content = content;
    }

    public BlackDo() {
    }

    public BlackDo isContentNull(String content){
        BusinessException.thorwExceptionIfTrue(
                StringUtils.isEmpty(content),
                ResponseErrorCodeEnum.ADDRESS_INVALID
        );
        return this;
    }
}

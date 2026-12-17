package com.swftcoin.swap.common.base;


import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.exception.NoRollbackException;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class BaseResponse<T> implements Serializable {

    @ApiModelProperty(value = "错误码", example = "800")
    private String resCode;

    @ApiModelProperty(value = "错误信息", example = "success")
    private String resMsg;


    @ApiModelProperty(value = "自定义返回对象")
    private T data;

    public BaseResponse() {
    }


    public BaseResponse(String resCode, String resMsg, T data) {
        this.resCode = resCode;
        this.resMsg = resMsg;
        this.data = data;
    }

    public BaseResponse(String code, String errorMsg) {
        this(code, errorMsg, null);
    }

    public BaseResponse(ResponseErrorCodeEnum errorEnum) {
        this(errorEnum.getCode(), errorEnum.getMsg());
    }

    public BaseResponse(BusinessException e) {
        this.resCode = e.getCode();
        this.resMsg = e.getMsg();
        this.data = (T) e.getData();
    }

    public BaseResponse(NoRollbackException e) {
        this.resCode = e.getCode();
        this.resMsg = e.getMsg();
        this.data = (T) e.getData();
    }

    public BaseResponse(ResponseErrorCodeEnum codeEnum, T data) {
        this.resCode = codeEnum.getCode();
        this.resMsg = codeEnum.getMsg();
        this.data = (T) data;
    }

    public BaseResponse(BusinessException e, String errorMsg) {
        this.resCode = e.getCode();
        this.resMsg = errorMsg != null ? errorMsg : e.getMsg();
    }

    public static <P> BaseResponse<P> success(P data) {
        return new BaseResponse<P>(ResponseErrorCodeEnum.SUCCESS, data);
    }

    public static <P> BaseResponse<P> success() {
        return new BaseResponse<P>(ResponseErrorCodeEnum.SUCCESS);
    }

    public String getResCode() {
        return resCode;
    }

    public void setResCode(String resCode) {
        this.resCode = resCode;
    }

    public String getResMsg() {
        return resMsg;
    }

    public void setResMsg(String resMsg) {
        this.resMsg = resMsg;
    }

    public void setData(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    @Override
    public String toString() {
        return "BaseResponse{" +
                "resCode=" + resCode +
                ", resMsg='" + resMsg + '\'' +
                ", data=" + data +
                '}';
    }
}

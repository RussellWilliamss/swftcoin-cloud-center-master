package com.swftcoin.infrastructure.exception;


import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;

public class BusinessException extends SystemInnerException {
    private ResponseErrorCodeEnum errorCodeEnum;
    private String code;
    private String msg;
    private String msgEn;
    private Object data;

    public BusinessException(ResponseErrorCodeEnum errorCodeEnum) {
        this(errorCodeEnum, null);
    }

    public BusinessException(ResponseErrorCodeEnum errorCodeEnum, Object data) {
        this(errorCodeEnum, null, data);
    }

    /**
     * 优先使用msg参数作为msg
     * @param errorCodeEnum
     * @param msg
     */
    public BusinessException(ResponseErrorCodeEnum errorCodeEnum, String msg) {
        this(errorCodeEnum, msg, null);
    }

    public BusinessException(ResponseErrorCodeEnum errorCodeEnum, String msg, Object data) {
        this.errorCodeEnum = errorCodeEnum != null ? errorCodeEnum : ResponseErrorCodeEnum.UNKNOW;
        this.code = this.errorCodeEnum.getCode();
        this.msg = msg == null ? this.errorCodeEnum.getMsg() : msg;
        this.msgEn = ObjectUtil.isEmpty(this.errorCodeEnum.getMsgEn()) ? null : this.errorCodeEnum.getMsgEn() ;
        this.data = data;
    }

    public BusinessException(String code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public BusinessException(String code, String msg, String msgEn) {
        this.code = code;
        this.msg = msg;
        this.msgEn = msgEn;
    }

    public BusinessException(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public BusinessException() {
        this(ResponseErrorCodeEnum.UNKNOW);
    }


    @Override
    public String getMessage() {
        return getMsg();
    }

    public String getMsg() {
        return msg;
    }

    public String getCode() {
        return code;
    }

    public Object getData() {
        return data;
    }

    public String getMsgEn() {
        return msgEn;
    }

    public BusinessException setData(Object data) {
        return new BusinessException(this.errorCodeEnum, this.getMsg(), data);
    }

    public ResponseErrorCodeEnum getErrorCodeEnum() {
        return errorCodeEnum;
    }

    public static void thorwExceptionIfNull(Object... params ) {
        if(params == null){
            throw  new BusinessException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
        }

        for (Object param : params) {
            if(param == null){
                throw  new BusinessException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
            }
        }
    }

    public static void thorwExceptionIfEmpty(Object... params) {
        if(ObjectUtil.isEmpty(params)){
            throw  new BusinessException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
        }

        for (Object param : params) {
            if(ObjectUtil.isEmpty(param)){
                throw  new BusinessException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
            }
        }
    }


    /**
     * 校验所有参数都为空
     * @param params
     */
    public static void thorwExceptionIfAllEmpty(Object... params ) {
        if(ObjectUtil.isAllEmpty(params)){
            throw  new BusinessException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
        }

    }

    public static void thorwExceptionIfNotEquals(Object  a, Object b, ResponseErrorCodeEnum responseErrorCodeEnum) {

        thorwExceptionIfNull(a, b, responseErrorCodeEnum);
        if(!a.equals(b)){
            throw  new BusinessException(responseErrorCodeEnum);
        }
    }

    public static void thorwExceptionIfFalse(boolean  a, ResponseErrorCodeEnum responseErrorCodeEnum) {
        if(!a){
            throw  new BusinessException(responseErrorCodeEnum);
        }
    }

    public static void thorwExceptionIfTrue(boolean  a, ResponseErrorCodeEnum responseErrorCodeEnum) {
        if(a){
            throw  new BusinessException(responseErrorCodeEnum);
        }
    }

    public static void thorwExceptionIfTrue(boolean  a, String code, String msg) {
        if(a){
            throw  new BusinessException(code, msg);
        }
    }
}

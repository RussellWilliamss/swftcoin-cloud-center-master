package com.swftcoin.infrastructure.exception;


import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;

public class NoRollbackException extends SystemInnerException {
    private ResponseErrorCodeEnum errorCodeEnum;
    private String code;
    private String msg;
    private Object data;

    public NoRollbackException(ResponseErrorCodeEnum errorCodeEnum) {
        this(errorCodeEnum, null);
    }

    public NoRollbackException(ResponseErrorCodeEnum errorCodeEnum, Object data) {
        this(errorCodeEnum, null, data);
    }

    /**
     * 优先使用msg参数作为msg
     * @param errorCodeEnum
     * @param msg
     */
    public NoRollbackException(ResponseErrorCodeEnum errorCodeEnum, String msg) {
        this(errorCodeEnum, msg, null);
    }

    public NoRollbackException(ResponseErrorCodeEnum errorCodeEnum, String msg, Object data) {
        this.errorCodeEnum = errorCodeEnum != null ? errorCodeEnum : ResponseErrorCodeEnum.UNKNOW;
        this.code = this.errorCodeEnum.getCode();
        this.msg = msg == null ? this.errorCodeEnum.getMsg() : msg;
        this.data = data;
    }

    public NoRollbackException() {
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
        return errorCodeEnum.getCode();
    }

    public Object getData() {
        return data;
    }

    public NoRollbackException setData(Object data) {
        return new NoRollbackException(this.errorCodeEnum, this.getMsg(), data);
    }

    public ResponseErrorCodeEnum getErrorCodeEnum() {
        return errorCodeEnum;
    }

    public static void thorwExceptionIfNull(Object... params ) {
        if(params == null){
            throw  new NoRollbackException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
        }

        for (Object param : params) {
            if(param == null){
                throw  new NoRollbackException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
            }
        }
    }

    public static void thorwExceptionIfEmpty(Object... params) {
        if(ObjectUtil.isEmpty(params)){
            throw  new NoRollbackException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
        }

        for (Object param : params) {
            if(ObjectUtil.isEmpty(param)){
                throw  new NoRollbackException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
            }
        }
    }


    /**
     * 校验所有参数都为空
     * @param params
     */
    public static void thorwExceptionIfAllEmpty(Object... params ) {
        if(ObjectUtil.isAllEmpty(params)){
            throw  new NoRollbackException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
        }

    }

    public static void thorwExceptionIfNotEquals(Object  a, Object b, ResponseErrorCodeEnum responseErrorCodeEnum) {

        thorwExceptionIfNull(a, b, responseErrorCodeEnum);
        if(!a.equals(b)){
            throw  new NoRollbackException(responseErrorCodeEnum);
        }
    }

    public static void thorwExceptionIfFalse(boolean  a, ResponseErrorCodeEnum responseErrorCodeEnum) {
        if(!a){
            throw  new NoRollbackException(responseErrorCodeEnum);
        }
    }

    public static void thorwExceptionIfTrue(boolean  a, ResponseErrorCodeEnum responseErrorCodeEnum) {
        if(a){
            throw  new NoRollbackException(responseErrorCodeEnum);
        }
    }

}

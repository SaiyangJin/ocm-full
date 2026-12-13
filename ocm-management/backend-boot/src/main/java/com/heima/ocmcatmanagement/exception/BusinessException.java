package com.heima.ocmcatmanagement.exception;

//1,基础业务异常
public class BusinessException extends RuntimeException{
    private Integer code;
    public BusinessException(String msg,Integer code){
        super(msg);
        this.code=code;
    }
    public Integer getCode() {
        return code;
    }
}

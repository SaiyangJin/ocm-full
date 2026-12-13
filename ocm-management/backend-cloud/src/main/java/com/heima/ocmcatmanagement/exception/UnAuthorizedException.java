package com.heima.ocmcatmanagement.exception;

public class UnAuthorizedException extends RuntimeException {
    private Integer code;

    public UnAuthorizedException(String message) {
        super(message);
    }

    public Integer getCode() {
        return code;
    }

}

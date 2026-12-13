package com.heima.ocmcatmanagement.exception;

import com.heima.ocmcatmanagement.entity.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

//这样就可以捕获所有异常了
@Slf4j
@RestControllerAdvice
//@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UnAuthorizedException.class)
    public  Result unAuthorizedEx(UnAuthorizedException e){
        return Result.error(401,e.getMessage());
    }
    @ExceptionHandler(BusinessException.class)
    public Result businessEx(BusinessException e){
        return Result.error(500,e.getMessage());
    }
    @ExceptionHandler(Exception.class)
    public Result ex(Exception e){
        return Result.error(500, !Objects.equals(e.getMessage(), "") ?e.getMessage():"系统开小差了");
    }

}

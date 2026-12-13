package com.heima.ocmcatmanagement.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {
    private Integer code;
    private String msg;
    private Object data;

    public static Result success(){
        return new Result(200,null,null);
    }

    public static Result success(Object data){
        return new Result(200,null,data);
    }

//    public static Result error(Integer code, Object data){
//        return new Result(code,null,data);
//    }
    public static Result error(Integer code,String msg){
        return new Result(code,msg,null);
    }

    public static Result error(String msg){
        return new Result(500,msg,null);
    }
    public static Result error(Integer code){
        return new Result(code,null,null);
    }
}

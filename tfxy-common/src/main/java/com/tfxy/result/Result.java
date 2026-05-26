package com.tfxy.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "通用返回结果")
public class Result<T> implements Serializable {//实现Serializable接口 为了支持对象的序列化与反序列化

    private Integer code; //编码，1，成功。0和其它数字为失败
    private String msg; //错误信息
    private T data; //数据

    //1.成功，无数据回调
    public static <T> Result<T> success(){
        Result<T> result = new Result<>();
        result.code = 1;
        return result;
    }

    //2.成功，有数据回调
    public static <T> Result<T> success(T object){
        Result<T> result = new Result<>();
        result.data = object;
        result.code = 1;
        return result;
    }

    //3.失败，有数据回调
    public static <T> Result<T> error(String msg){
        Result result = new Result();
        result.msg = msg;
        result.code = 0;
        return result;
    }
}

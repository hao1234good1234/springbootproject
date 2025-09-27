package com.happy.result;

import com.happy.constant.CommonConstant;
import com.happy.enums.CodeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> {
    // 响应的状态码
    private int code;
    // 响应的消息描述
    private String msg;
    // 响应的对象
    private T data;
    // 成功。不携带任何数据
    public static <T> Result<T> success() {
        return Result.<T>builder()
                .code(CodeEnum.OK.getCode())
                .msg(CodeEnum.OK.getMsg())
                .build();
    }
    // 成功。携带数据
    public static <T> Result<T> success(T data) {
        return Result.<T>builder()
                .code(CodeEnum.OK.getCode())
                .msg(CodeEnum.OK.getMsg())
                .data(data)
                .build();
    }
    // 失败。默认的状态码400，失败是不携带任何数据的
    public static <T> Result<T> fail() {
        return Result.<T>builder()
                .code(CodeEnum.FAIL.getCode())
                .msg(CodeEnum.FAIL.getMsg())
                .build();
    }

    // 失败。特定的状态码和特定的信息
    public static <T> Result<T> fail(CodeEnum codeEnum) {
        return Result.<T>builder()
                .code(codeEnum.getCode())
                .msg(codeEnum.getMsg())
                .build();
    }

}

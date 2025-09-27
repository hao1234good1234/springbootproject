package com.happy.exception;

import com.happy.common.Result;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.validation.method.ParameterValidationResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.HashMap;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // 处理controller方法上的形式参数（包装类 String 和日期的处理）
    @ExceptionHandler(value = HandlerMethodValidationException.class)
    public Result<?> validationException(HandlerMethodValidationException e) {
        List<ParameterValidationResult> valueResults = e.getValueResults();
        HashMap<String, String> data = new HashMap<>(valueResults.size());
        for (ParameterValidationResult valueResult : valueResults) {
            // 获取参数名称
            String name = valueResult.getMethodParameter().getParameter().getName();
            // 获取参数错误信息
            String defaultMessage = valueResult.getResolvableErrors().get(0).getDefaultMessage();
            data.put(name, defaultMessage);
        }
        return new Result<>(400, "参数错误", data);
    }
    // 处理自定义类
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public Result<?> validationException(MethodArgumentNotValidException e) {
        List<ObjectError> allErrors = e.getAllErrors();
        HashMap<String, String> data = new HashMap<>();
        for (ObjectError objectError : allErrors) {
            // 将objectError转换为FieldError
            FieldError fieldError = (FieldError) objectError;
            String field = fieldError.getField();
            String defaultMessage = fieldError.getDefaultMessage();
            data.put(field, defaultMessage);
        }
        return new Result<>(400, "参数错误", data);
    }

}

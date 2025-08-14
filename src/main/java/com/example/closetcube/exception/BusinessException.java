package com.example.closetcube.exception;

import com.example.closetcube.enums.ErrorCode;
import lombok.Data;

@Data
/**
 * 自定义业务异常类，继承自RuntimeException
 * 用于处理业务逻辑中的异常情况
 */
public class BusinessException extends RuntimeException {
    // 错误码属性
    ErrorCode errorCode;

    /**
     * 带错误信息的构造方法
     * @param message 错误信息
     */
    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(ErrorCode errorCode,String message) {
        this.errorCode = errorCode;
    }
}

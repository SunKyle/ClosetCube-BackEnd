package com.example.closetcube.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    SUCCESS(200, "操作成功"),
    FAIL(500, "操作失败"),

    // 通用错误码
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不支持"),

    // 业务错误码
    USER_NOT_FOUND(1001, "用户不存在"),
    PASSWORD_ERROR(1002, "密码错误"),
    CATEGORY_NOT_FOUND(2001, "分类不存在"),
    CLOTHES_NOT_FOUND(2002, "衣物不存在"),
    ADD_CATEGORY_FAILED(2003, "新增分类失败"),
    ADD_CLOTHES_FAILED(2004, "新增衣物失败"),
    DELETE_CATEGORY_FAILED(2005, "删除分类失败"),
    DELETE_CLOTHES_FAILED(2006, "删除衣物失败"),

    // 系统错误码
    SYSTEM_ERROR(5000, "系统繁忙，请稍后再试");

    private final int code;
    private final String message;
}

package com.bulkflow.supply.platform.eb7747u20241f109.shared.application.result;

import jdk.internal.org.commonmark.node.Code;

public record ApplicationError(Code code, String message) {
    public enum Code { VALIDATION_ERROR, NOT_FOUND, CONFLICT, UNPROCESSABLE }
    public static ApplicationError validationError(String key) { return new ApplicationError(Code.VALIDATION_ERROR, key); }
    public static ApplicationError notFound(String key) { return new ApplicationError(Code.NOT_FOUND, key); }
    public static ApplicationError conflict(String key) { return new ApplicationError(Code.CONFLICT, key); }
    public static ApplicationError unprocessable(String key) { return new ApplicationError(Code.UNPROCESSABLE, key); }
}
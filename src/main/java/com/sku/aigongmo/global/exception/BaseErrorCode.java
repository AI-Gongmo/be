package com.sku.aigongmo.global.exception;

public interface BaseErrorCode {

    String getCode();
    String getMessage();
    int getHttpStatus();
}

/* 
 * Copyright (c) 팀명 
 */
package com.sku.aigongmo.global.exception;

import com.sku.aigongmo.global.exception.model.BaseErrorCode;

import lombok.Getter;

@Getter
public class CustomException extends RuntimeException {

  private final BaseErrorCode errorCode;

  public CustomException(BaseErrorCode errorCode) {
    super(errorCode.getMessage());
    this.errorCode = errorCode;
  }
}

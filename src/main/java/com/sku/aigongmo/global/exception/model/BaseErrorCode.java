/* 
 * Copyright (c) 팀명 
 */
package com.sku.aigongmo.global.exception.model;

import org.springframework.http.HttpStatus;

public interface BaseErrorCode {

  String getCode();

  String getMessage();

  HttpStatus getStatus();
}

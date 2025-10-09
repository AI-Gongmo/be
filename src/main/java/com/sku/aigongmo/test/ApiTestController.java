/* 
 * Copyright (c) 팀명 
 */
package com.sku.aigongmo.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class ApiTestController {

  @GetMapping
  public String testController() {
    return "성공";
  }
}

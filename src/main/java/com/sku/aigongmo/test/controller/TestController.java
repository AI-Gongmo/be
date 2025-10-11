package com.sku.aigongmo.test.controller;

import com.sku.aigongmo.global.response.SuccessResponse;
import com.sku.aigongmo.test.dto.TestDto;
import com.sku.aigongmo.test.service.TestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
@Slf4j
public class TestController implements TestControllerApi {

    private final TestService testService;

    @GetMapping
    public SuccessResponse<TestDto> getTest() {
        TestDto res = testService.getTest();
        return SuccessResponse.of(res);
    }
}

package com.sku.aigongmo.test.service;

import com.sku.aigongmo.test.dto.TestDto;
import com.sku.aigongmo.test.repository.TestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TestServiceImpl implements TestService {

    private final TestRepository testRepository;

    @Override
    public TestDto getTest() {
        return TestDto.builder().name("이름 테스트").build();
    }
}

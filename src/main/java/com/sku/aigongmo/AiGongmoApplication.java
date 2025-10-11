package com.sku.aigongmo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class AiGongmoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiGongmoApplication.class, args);
        System.out.println("프로젝트 정상 실행 완료");
    }
}

package com.sku.aigongmo.global.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    @Value("${swagger.server.profile}")
    private String profileUrl;

    @Value("${swagger.server.name}")
    private String profileName;

    @Bean
    public OpenAPI customOpenAPI() {
        Server server = new Server().url(profileUrl + contextPath).description(profileName + " Server");

        return new OpenAPI()
                .addServersItem(server)
                .info(
                        new Info()
                                .title("제12회 전국 ICT융합 공모전 명세서")
                                .version("1.0")
                                .description(
                                        """
                                                # 제12회 전국 ICT융합 공모전 프로젝트 - 서비스명
                                                
                                                ## 주의사항
                                                - 파일 업로드 크기 제한: 5MB (1개 파일 크기)
                                                
                                                ## 문의
                                                - 기술 문의: unijun0109@gmail.com, kms0217117@gmail.com
                                                - 일반 문의: unijun0109@gmail.com, kms0217117@gmail.com
                                                """));
    }

    @Bean
    public GroupedOpenApi apiGroup() {
        return GroupedOpenApi.builder().group("api").pathsToMatch("/**").build();
    }
}

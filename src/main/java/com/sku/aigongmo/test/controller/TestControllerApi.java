package com.sku.aigongmo.test.controller;

import com.sku.aigongmo.global.response.SuccessResponse;
import com.sku.aigongmo.test.dto.TestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Swagger
 */
@Tag(name = "테스트 용으로 만든 API", description = "모두 접근 가능")
public interface TestControllerApi {


    @Operation(summary = "[GET 테스트] 간단한 테스트용 API")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = String.class),
                            examples = @ExampleObject(
                                    name = "성공 예시",
                                    value = """
                                            {
                                              "timestamp": "2025-10-11T22:30:30.238513",
                                              "isSuccess": true,
                                              "code": "200",
                                              "message": "호출에 성공하였습니다.",
                                              "data": { "name": "이름 테스트" }
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping
    SuccessResponse<TestDto> getTest();
}

package com.sku.aigongmo.global.exception;

import com.sku.aigongmo.global.exception.model.BaseErrorCode;
import com.sku.aigongmo.global.response.BaseResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

/**
 * 전역 예외를 처리하는 핸들러 클래스. Spring MVC 전역에서 발생하는 예외를 일관된 응답 형식으로 변환한다.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 커스텀 예외(CustomException)를 처리한다.
     *
     * @param ex 발생한 CustomException
     * @return 예외 코드 및 메시지를 포함한 ResponseEntity
     */
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<BaseResponse<Object>> handleCustomException(CustomException ex) {
        BaseErrorCode errorCode = ex.getErrorCode();
        log.error("Custom 오류 발생: {}", ex.getMessage());
        return ResponseEntity.status(errorCode.getStatus())
                .body(BaseResponse.error(errorCode.getStatus().value(), ex.getMessage()));
    }

    /**
     * 요청 본문 검증 실패(MethodArgumentNotValidException)를 처리한다. 유효성 검증에 실패한 필드와 메시지를 로그로 남긴다.
     *
     * @param ex 유효성 검증 예외
     * @return 400 Bad Request 응답
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse<Object>> handleValidationException(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors =
                ex.getBindingResult().getFieldErrors().stream()
                        .collect(
                                Collectors.toMap(
                                        FieldError::getField,
                                        DefaultMessageSourceResolvable::getDefaultMessage,
                                        (existing, replacement) -> existing));
        log.warn("Validation 오류 발생: {}", errors);
        return ResponseEntity.badRequest().body(BaseResponse.error(400, "입력값 검증 실패"));
    }

    /**
     * 잘못된 인자 전달(IllegalArgumentException)을 처리한다.
     *
     * @param ex 잘못된 인자 예외
     * @return 400 Bad Request 응답
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<BaseResponse<Object>> handleIllegalArgumentException(
            IllegalArgumentException ex) {
        log.warn("잘못된 요청 파라미터: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(BaseResponse.error(400, ex.getMessage()));
    }

    /**
     * 예기치 못한 모든 일반 예외(Exception)를 처리한다. 내부 서버 오류로 간주한다.
     *
     * @param ex 발생한 예외
     * @return 500 Internal Server Error 응답
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse<Object>> handleException(Exception ex) {
        log.error("Server 오류 발생: ", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(BaseResponse.error(500, "예상치 못한 서버 오류가 발생했습니다."));
    }

    /**
     * NullPointerException을 처리한다. 서버 내부 로직 오류로 간주한다.
     *
     * @param ex NullPointerException
     * @return 500 Internal Server Error 응답
     */
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<BaseResponse<Object>> handleNullPointerException(NullPointerException ex) {
        log.error("NullPointerException 발생: ", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(BaseResponse.error(500, "서버 내부 처리 중 오류가 발생했습니다."));
    }
}

package com.rikkei.session11.advise;

import com.rikkei.session11.model.dto.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalHandleException {
    @ExceptionHandler(value = Exception.class)
    public ResponseEntity<ApiResponse<String>> handleException(Exception e) {
        log.error(e.getMessage());
        return new ResponseEntity<>(new ApiResponse<>(
                false,
                "Lỗi dữ liệu",
                null,
                HttpStatus.BAD_REQUEST
        ),HttpStatus.BAD_REQUEST);
    }
}

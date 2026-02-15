package com.waras.product_service.util;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.function.Function;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.waras.product_service.dto.pagination.PageResponse;

public class MessageUtil {
    public static ResponseEntity<Map<String,Object>> error(
        String errorType,
        HttpStatus httpStatus,
        int status,
        String msg
    ) {
        return ResponseEntity.status(httpStatus).body(
            Map.of(
                "timestamp", LocalDateTime.now(),
                "status", status,
                "error", errorType,
                "message", msg
            )
        );
    }

    public static <T, R> ResponseEntity<PageResponse<R>> successPaged(
        Page<T> paged,
        Function<T, R> mapper
    ) {
        PageResponse<R> response = new PageResponse<>(
            paged.getContent().stream().map(mapper).toList(),
            paged.getNumber(),
            paged.getSize(),
            paged.getTotalElements(),
            paged.getTotalPages()
        );

        return ResponseEntity
            .status(HttpStatus.OK)
            .header("X-Total-Count", String.valueOf(paged.getTotalElements()))
            .body(response);
    }
}

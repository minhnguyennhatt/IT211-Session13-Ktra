package com.kiemtra.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class ApiResponse<T> {
    private int statusCode;

    private String message;

    private T data;

    private Object error;

    private LocalDateTime timestamp;
}

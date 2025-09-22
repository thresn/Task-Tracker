package com.springboot1.domain.dto;

public record ErrorResponse(
    int status,
    String message,
    String details
) {


}

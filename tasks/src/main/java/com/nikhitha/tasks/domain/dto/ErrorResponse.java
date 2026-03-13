package com.nikhitha.tasks.domain.dto;

public record ErrorResponse( int status,
                             String message,
                             String details ) {
}

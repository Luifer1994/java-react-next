package com.saas.tenant.global.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class MissingTenantHeaderException extends RuntimeException {
    public MissingTenantHeaderException(String message) {
        super(message);
    }
}

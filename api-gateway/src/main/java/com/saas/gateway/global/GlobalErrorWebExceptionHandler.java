package com.saas.gateway.global;

import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Order(-2)
public class GlobalErrorWebExceptionHandler implements ErrorWebExceptionHandler {

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        String message = ex.getMessage();

        if (ex instanceof org.springframework.web.server.ResponseStatusException) {
            status = HttpStatus.resolve(((org.springframework.web.server.ResponseStatusException) ex).getStatusCode().value());
        }

        return GatewayResponse.send(exchange, message != null ? message : "Unknown Error", status);
    }
}



package com.saas.gateway.global;

import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

public class GatewayResponse {

    public static Mono<Void> send(ServerWebExchange exchange, String message, HttpStatus status) {
        return send(exchange, message, status, null);
    }

    public static Mono<Void> send(ServerWebExchange exchange, String message, HttpStatus status, Object data) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String dataJson = data != null ? "\"" + data.toString().replace("\"", "'") + "\"" : "null";
        String jsonResponse = String.format(
            "{\"data\":%s,\"message\":\"%s\",\"timestamp\":\"%s\",\"status\":%d}",
            dataJson,
            message != null ? message.replace("\"", "'") : "Unknown Error",
            LocalDateTime.now().toString(),
            status.value()
        );

        DataBuffer buffer = response.bufferFactory().wrap(jsonResponse.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }
}

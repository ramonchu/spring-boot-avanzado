// Apartado 18.5.1: Rutas, filtros y predicados
package com.ejemplo.gateway;

import java.util.UUID;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class CorrelationFilter
        implements GlobalFilter, Ordered {

    private static final String
        CORRELATION_ID = "X-Correlation-Id";

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {
        String id = exchange.getRequest()
            .getHeaders()
            .getFirst(CORRELATION_ID);
        if (id == null) {
            id = UUID.randomUUID().toString();
        }
        ServerHttpRequest request =
            exchange.getRequest()
                .mutate()
                .header(CORRELATION_ID, id)
                .build();
        return chain.filter(
            exchange.mutate()
                .request(request)
                .build());
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }
}

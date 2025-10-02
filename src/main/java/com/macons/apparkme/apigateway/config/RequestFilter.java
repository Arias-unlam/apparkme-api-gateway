package com.macons.apparkme.apigateway.config;

import com.macons.apparkme.apigateway.dto.ParkingDTO;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class RequestFilter implements GatewayFilter {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        Object body = exchange.getAttribute("cachedRequestBodyObject");
        System.out.println("in request filter");
        if(body instanceof ParkingDTO) {
            System.out.println("body:" + (ParkingDTO) body);
        }
        else if(body instanceof Object) {
            System.out.println("body:" + (Object) body);
        }
        return chain.filter(exchange);
    }
}
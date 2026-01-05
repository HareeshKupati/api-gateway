package com.hbk.api_gateway.filter;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Predicate;

@Component
public class RouteValidator {

    public static final List<String> opnEndpoints = List.of("/auth/token", "/eureka");

    public Predicate<ServerHttpRequest> isSecured = request ->opnEndpoints.stream().noneMatch(uri -> request.getURI().getPath().contains(uri));


}

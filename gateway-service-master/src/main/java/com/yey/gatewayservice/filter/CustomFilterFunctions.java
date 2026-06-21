package com.yey.gatewayservice.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.cloud.gateway.server.mvc.common.Shortcut;
import org.springframework.cloud.gateway.server.mvc.filter.CircuitBreakerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.filter.SimpleFilterSupplier;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.util.CollectionUtils;
import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author yey
 * @since 2026-05-21
 */
public class CustomFilterFunctions {
    private static final SecretKey KEY = Keys.hmacShaKeyFor("2PyFrP6LhbysD267ycBeqFQVMH8K2EvS".getBytes(StandardCharsets.UTF_8));
    private static final Set<String> ALLOWED_PATHS = Set.of("/v1/user/login", "/register");

    @Shortcut
    public static HandlerFilterFunction<ServerResponse, ServerResponse> token(String header) {
        return (request, next) -> {
            List<String> tokenValues = request.headers().header(header);
            if (CollectionUtils.isEmpty(tokenValues)) {
                if (ALLOWED_PATHS.contains(request.uri().getPath())) {
                    return next.handle(request);
                }
                return ServerResponse.status(HttpStatus.UNAUTHORIZED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(Map.of("code", 1, "msg", "请先登录"));
            }
            String token = tokenValues.getFirst();
            Claims claims;
            try {
                claims = Jwts.parser().verifyWith(KEY).build().parseSignedClaims(token).getPayload();
            } catch (JwtException e) {
                return ServerResponse.status(HttpStatus.UNAUTHORIZED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(Map.of("code", 1, "msg", "token无效，请重新登录"));
            }
            ServerRequest modifiedRequest = ServerRequest.from(request)
                    .header("X-User-Id", String.valueOf(claims.get("id", Integer.class)))
                    .header("X-Username", claims.getSubject())
                    .header("X-Role-Ids", claims.get("roleIdList", String.class))
                    .build();
            return next.handle(modifiedRequest);
        };
    }

    public static class FilterSupplier extends SimpleFilterSupplier {

        public FilterSupplier() {
            super(CustomFilterFunctions.class);
        }

    }
}

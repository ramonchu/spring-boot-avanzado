// Apartado 9.10.2: Implementación con Bucket4j
package com.ejemplo.catalogo;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class RateLimitingFilter
        implements Filter {

    private final Map<String, Bucket> buckets =
        new ConcurrentHashMap<>();

    private Bucket newBucket() {
        return Bucket.builder()
            .addLimit(Bandwidth.classic(
                100,
                Refill.greedy(100,
                    Duration.ofMinutes(1))))
            .build();
    }

    @Override
    public void doFilter(
            ServletRequest req,
            ServletResponse res,
            FilterChain chain)
            throws IOException,
                   ServletException {
        HttpServletRequest request =
            (HttpServletRequest) req;
        String clientId = request
            .getRemoteUser();
        if (clientId == null) {
            clientId = request.getRemoteAddr();
        }
        Bucket bucket = buckets
            .computeIfAbsent(
                clientId, k -> newBucket());
        if (bucket.tryConsume(1)) {
            chain.doFilter(req, res);
        } else {
            HttpServletResponse response =
                (HttpServletResponse) res;
            response.setStatus(429);
            response.setHeader(
                "Retry-After", "60");
            response.getWriter()
                .write("Too Many Requests");
        }
    }
}

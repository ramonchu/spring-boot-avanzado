// Apartado 5.7.2: HandlerInterceptor
package com.ejemplo.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class TimingInterceptor
        implements HandlerInterceptor {
    final Logger log = LoggerFactory
        .getLogger(getClass());
    public boolean preHandle(
            HttpServletRequest req,
            HttpServletResponse res,
            Object h) {
        req.setAttribute("t0",
            System.nanoTime());
        return true;
    }
    public void afterCompletion(
            HttpServletRequest req,
            HttpServletResponse res,
            Object h, Exception ex) {
        long ms = (System.nanoTime()
            - (long) req.getAttribute(
              "t0")) / 1_000_000;
        log.info("{} {} {}ms",
            req.getMethod(),
            req.getRequestURI(), ms);
    }
}

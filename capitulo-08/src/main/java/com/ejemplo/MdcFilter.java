// Apartado 8.5.2: MDC y correlación de logs
package com.ejemplo;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class MdcFilter
    extends OncePerRequestFilter {
  @Override
  protected void doFilterInternal(
      HttpServletRequest req,
      HttpServletResponse res,
      FilterChain chain)
      throws ServletException, IOException {
    try {
      var uid = req.getHeader("X-User-Id");
      if (uid != null) MDC.put("userId", uid);
      chain.doFilter(req, res);
    } finally {
      MDC.remove("userId");
    }
  }
}

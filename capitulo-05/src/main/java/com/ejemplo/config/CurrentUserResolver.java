// Apartado 5.7.3: HandlerMethodArgumentResolver personalizado
package com.ejemplo.config;

import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;
import org.springframework.web.server.ResponseStatusException;

@Component
public class CurrentUserResolver
      implements
      HandlerMethodArgumentResolver {
    public boolean supportsParameter(
            MethodParameter p) {
        return p.hasParameterAnnotation(
            CurrentUser.class);
    }
    public Object resolveArgument(
          MethodParameter p,
          ModelAndViewContainer mvc,
          NativeWebRequest web,
          WebDataBinderFactory b) {
        var uid =
            web.getHeader("X-User-Id");
        if (uid == null
                || !uid.matches("\\d{1,18}"))
            throw
              new ResponseStatusException(
                HttpStatus.UNAUTHORIZED);
        return new UserInfo(
            Long.parseLong(uid));
    }
}

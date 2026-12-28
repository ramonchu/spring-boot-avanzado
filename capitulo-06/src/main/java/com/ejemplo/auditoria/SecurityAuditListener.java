// Apartado 6.6.3: Auditoría de seguridad: registrar intentos de acceso fallidos
package com.ejemplo.auditoria;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AbstractAuthenticationEvent;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.authorization.event.AuthorizationDeniedEvent;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SecurityAuditListener {

    @EventListener
    public void onAuthSuccess(
            AuthenticationSuccessEvent event) {
        log.info("AUTH_SUCCESS usuario={} ip={}",
            event.getAuthentication().getName(),
            extractIp(event));
    }

    @EventListener
    public void onAuthFailure(
            AbstractAuthenticationFailureEvent event) {
        var auth = event.getAuthentication();
        // Con JWT, getName() es el token
        // completo: no debe ir al log
        var usuario = auth instanceof
                BearerTokenAuthenticationToken
            ? "(token)" : auth.getName();
        log.warn("AUTH_FAILURE usuario={} causa={} ip={}",
            usuario,
            event.getException().getMessage(),
            extractIp(event));
    }

    @EventListener
    public void onAccessDenied(
            AuthorizationDeniedEvent<?> event) {
        log.warn("ACCESS_DENIED usuario={} recurso={}",
            event.getAuthentication().get().getName(),
            extractRecurso(event));
    }

    private String extractIp(
            AbstractAuthenticationEvent event) {
        if (event.getAuthentication()
                .getDetails() instanceof WebAuthenticationDetails d) {
            return d.getRemoteAddress();
        }
        return "desconocida";
    }

    private String extractRecurso(
            AuthorizationDeniedEvent<?> event) {
        if (event.getSource()
                instanceof HttpServletRequest req) {
            return req.getRequestURI();
        }
        return event.getSource().toString();
    }
}

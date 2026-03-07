package com.hnkharade.harshad.securityApp.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class LoggingFilter extends OncePerRequestFilter {

    @Autowired
    @Qualifier("handlerExceptionResolver")
    private final HandlerExceptionResolver handlerExceptionResolver;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        long startTime = System.currentTimeMillis();

        try {

            log.info("Incoming Request: [{}] {}", request.getMethod(), request.getRequestURI());

            log.info("query: {}", request.getQueryString());
            log.info("host: {}", request.getHeader("host"));
            log.info("content-type: {}", request.getContentType());
            log.info("user-agent: {}", request.getHeader("user-agent"));
            log.info("client IP: {}", request.getRemoteAddr());

            String authorization = request.getHeader("Authorization");
            if (authorization != null && authorization.startsWith("Bearer ")) {
                log.info("Authorization: Bearer ****");
            }

            request.getParameterMap().forEach((key, value) ->
                    log.info("parameter: [{}] {}", key, String.join(",", value)));

            if (SecurityContextHolder.getContext().getAuthentication() != null) {
                String user = SecurityContextHolder.getContext().getAuthentication().getName();
                log.info("user: {}", user);
            }

            filterChain.doFilter(request, response);

            long duration = System.currentTimeMillis() - startTime;

            log.info("Response: status={} time={}ms", response.getStatus(), duration);

        } catch (Exception exception) {
            handlerExceptionResolver.resolveException(request, response, null, exception);
        }
    }
}

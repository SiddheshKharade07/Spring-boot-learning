package com.hnkharade.harshad.prod_ready_features.advice;

import org.springframework.core.MethodParameter;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.ByteArrayHttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice
public class GlobalResponseHandler implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType,
                            Class<? extends HttpMessageConverter<?>> converterType) {

        String packageName = returnType.getContainingClass().getPackageName();

        // Apply only to your controllers
        return packageName.startsWith(
                "com.hnkharade.harshad.prod_ready_features.controllers"
        );
    }

    @Nullable
    @Override
    public Object beforeBodyWrite(@Nullable Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {

        // Already wrapped
        if (body instanceof ApiResponse<?>) {
            return body;
        }

        // Skip String responses
        if (selectedConverterType == StringHttpMessageConverter.class) {
            return body;
        }

        // Skip byte[] responses
        if (selectedConverterType == ByteArrayHttpMessageConverter.class) {
            return body;
        }

        // Skip file/resource responses
        if (body instanceof Resource) {
            return body;
        }

        return new ApiResponse<>(body);
    }
}

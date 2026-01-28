package com.example.adminservice.config;

import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

@Configuration
public class FeignJWTInterceptorConfig {
    @Bean
    public RequestInterceptor jwtRequestInterceptor() {
        return requestTemplate -> {

            RequestAttributes requestAttributes =
                    RequestContextHolder.getRequestAttributes();

            if (requestAttributes != null) {
                String token = (String) requestAttributes.getAttribute(
                        "JWT_TOKEN",
                        RequestAttributes.SCOPE_REQUEST
                );

                if (token != null) {
                    requestTemplate.header(
                            "Authorization",
                            "Bearer " + token
                    );
                }
            }
        };
    }
}


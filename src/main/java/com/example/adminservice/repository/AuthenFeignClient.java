package com.example.adminservice.repository;

import com.example.adminservice.config.FeignJWTInterceptorConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="authenservice", configuration = FeignJWTInterceptorConfig.class)
public interface AuthenFeignClient {
    @PostMapping("/v1/auth/create")
    String createAuth(@RequestParam String customerId);
}

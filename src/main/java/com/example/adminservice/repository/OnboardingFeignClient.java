package com.example.adminservice.repository;

import com.example.adminservice.config.FeignJWTInterceptorConfig;
import com.example.adminservice.dto.CustomerResponseDto;
import com.example.adminservice.dto.KYCDocsDetailDto;
import com.example.adminservice.dto.KycUpdateResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name="onboardingservice", configuration = FeignJWTInterceptorConfig.class)
public interface OnboardingFeignClient {
    @GetMapping("v1/core/customers")
    List<CustomerResponseDto> getAllCustomers();

    @GetMapping("v1/core/get-kyc")
    KYCDocsDetailDto getCustomerKYC(@RequestParam String customerId);

    @GetMapping("v1/core/view-kyc")
    String getSignedUrlForKYC(@RequestParam String imageKey);

    @PostMapping("v1/core/approve-kyc")
    KycUpdateResponse approveKYC(@RequestParam String customerId, @RequestParam String adminId);

    @PostMapping("v1/core/reject-kyc")
    KycUpdateResponse rejectKYC(@RequestParam String customerId, @RequestParam String adminId);

    @PostMapping("v1/core/mark-upload-failed-kyc")
    String markUploadFailedKYC(@RequestParam String customerId);
}

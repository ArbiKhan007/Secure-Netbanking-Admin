package com.example.adminservice.service;

import com.example.adminservice.dto.*;
import com.example.adminservice.enums.KycStatus;
import com.example.adminservice.exceptions.InvalidCredentialsException;
import com.example.adminservice.exceptions.KYCNotFoundException;
import com.example.adminservice.exceptions.UserNotFoundException;
import com.example.adminservice.model.Admin;
import com.example.adminservice.repository.AdminRepository;
import com.example.adminservice.repository.AuthenFeignClient;
import com.example.adminservice.repository.OnboardingFeignClient;
import feign.FeignException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AdminService {
    private final AdminRepository adminRepository;
    private final OnboardingFeignClient onboardingFeignClient;
    private final PasswordEncoder passwordEncoder;
    private final AuthenFeignClient authenFeignClient;

    public AdminService(
            AdminRepository adminRepository,
            OnboardingFeignClient onboardingFeignClient,
            PasswordEncoder passwordEncoder,
            AuthenFeignClient authenFeignClient
    ){
        this.adminRepository=adminRepository;
        this.onboardingFeignClient=onboardingFeignClient;
        this.passwordEncoder=passwordEncoder;
        this.authenFeignClient=authenFeignClient;
    }

    public List<CustomerResponseDto> getCustomers(){
        return onboardingFeignClient.getAllCustomers();
    }

    public Admin createDummyAdmin(CreateAdminDto adminDto){
        Admin admin=Admin
                .builder()
                .adminId(generateAdminId())
                .fullname(adminDto.getFullname())
                .email(adminDto.getEmail())
                .password(passwordEncoder.encode(adminDto.getPassword()))
                .createdAt(LocalDateTime.now())
                .build();
        return adminRepository.save(admin);
    }

    public Admin signIn(AdminLoginDto adminLoginDto) {
        Admin admin=adminRepository.findAdminByEmail(adminLoginDto.getEmail()).orElseThrow(
                () -> new UserNotFoundException("User is not registered")
        );
        if(passwordEncoder.matches(adminLoginDto.getPassword(), admin.getPassword())){
            return admin;
        }

        throw new InvalidCredentialsException("Provided user credentials are wrong");
    }

    private String generateAdminId() {
        return "ADMIN-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public KYCDocsDetailDto getCustomerKYC(String customerId) {
        try {
            return onboardingFeignClient.getCustomerKYC(customerId);
        } catch (FeignException.NotFound ex) {
            throw new KYCNotFoundException("KYC not found for customer");
        }
    }

    public KycUpdateResponse approveKyc(String customerId, String adminId){
        KycUpdateResponse kycUpdateResponse=onboardingFeignClient.approveKYC(customerId, adminId);
        if(kycUpdateResponse.getCurrentStatus()==KycStatus.APPROVED){
            //KYC approved so sending request to Authen Service to issue password
            authenFeignClient.createAuth(kycUpdateResponse.getCustomerId());
        }

        return kycUpdateResponse;
    }


    public KycUpdateResponse rejectKYC(String customerId, String adminId) {
        return onboardingFeignClient.rejectKYC(customerId, adminId);
    }

    public String markFailedUploadKYC(String customerId) {
        return onboardingFeignClient.markUploadFailedKYC(customerId);
    }

    public String getSignedUrlForKYC(String imageKey) {
        return onboardingFeignClient.getSignedUrlForKYC(imageKey);
    }
}


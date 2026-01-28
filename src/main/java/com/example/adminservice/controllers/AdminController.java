package com.example.adminservice.controllers;

import com.example.adminservice.dto.AdminLoginDto;
import com.example.adminservice.dto.CreateAdminDto;
import com.example.adminservice.dto.SuccessfullyLoginDto;
import com.example.adminservice.model.Admin;
import com.example.adminservice.security.JwtUtil;
import com.example.adminservice.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
* Contains endpoints for Login,
*
* */
@RestController
@RequestMapping("/v1/admin")
public class AdminController {
    private final AdminService adminService;
    private final JwtUtil jwtUtil;

    public AdminController(AdminService adminService, JwtUtil jwtUtil){
        this.adminService=adminService;
        this.jwtUtil=jwtUtil;
    }

    @GetMapping("/customers")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllCustomers(){
        return ResponseEntity.ok(adminService.getCustomers());
    }

    @GetMapping("/get-kyc")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getCustomerKYC(@RequestParam String customerId){
        return ResponseEntity.ok(adminService.getCustomerKYC(customerId));
    }

    @PostMapping("/approve-kyc")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> approveKYC(@RequestParam String customerId, @RequestParam String adminId){
        return ResponseEntity.ok(adminService.approveKyc(customerId, adminId));
    }

    @PostMapping("/reject-kyc")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> rejectKYC(@RequestParam String customerId, @RequestParam String adminId){
        return ResponseEntity.ok(adminService.rejectKYC(customerId, adminId));
    }

    @PostMapping("/mark-failed-upload-kyc")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> markFailedUploadKYC(@RequestParam String customerId){
        return ResponseEntity.ok(adminService.markFailedUploadKYC(customerId));
    }

    @GetMapping("/view-kyc")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getSignedUrlForKYCDoc(@RequestParam String imageKey){
        return ResponseEntity.ok(adminService.getSignedUrlForKYC(imageKey));
    }

    @PostMapping("/create")
    public ResponseEntity<?> createDummyAdmin(@RequestBody CreateAdminDto adminDto){
        return ResponseEntity.ok(adminService.createDummyAdmin(adminDto));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AdminLoginDto adminLoginDto){
        Admin admin=adminService.signIn(adminLoginDto);
        String token=jwtUtil.encryptToken(admin.getAdminId(), List.of("ADMIN"));
        return ResponseEntity.ok(new SuccessfullyLoginDto(token, admin.getFullname()));
    }
}

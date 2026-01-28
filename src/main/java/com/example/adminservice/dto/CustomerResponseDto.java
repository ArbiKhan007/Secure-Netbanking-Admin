package com.example.adminservice.dto;

import com.example.adminservice.enums.KycStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponseDto {
    private String customerId;
    private String fullName;
    private String email;
    private KycStatus kycStatus;
    private LocalDateTime createdAt;
}
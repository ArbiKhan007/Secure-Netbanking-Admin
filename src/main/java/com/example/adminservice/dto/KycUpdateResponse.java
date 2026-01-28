package com.example.adminservice.dto;

import com.example.adminservice.enums.KycStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class KycUpdateResponse {
    private String customerId;
    private String kycId;
    private KycStatus previousStatus;
    private KycStatus currentStatus;
    private String actionBy;        // adminId
    private String remarks;         // optional (reason for reject / approve)
    private LocalDateTime updatedAt;
}


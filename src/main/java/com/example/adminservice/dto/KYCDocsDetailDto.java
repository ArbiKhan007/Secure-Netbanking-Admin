package com.example.adminservice.dto;

import com.example.adminservice.enums.KycStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KYCDocsDetailDto {
    private String documentType;
    private String documentFrontKey;
    private String documentBackKey;
    private KycStatus kycStatus;
}

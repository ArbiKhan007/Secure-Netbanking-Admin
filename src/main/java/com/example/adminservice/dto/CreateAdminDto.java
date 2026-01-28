package com.example.adminservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAdminDto {
    @NotBlank
    private String fullname;
    @NotBlank
    private String email;
    @NotBlank
    private String password;
}

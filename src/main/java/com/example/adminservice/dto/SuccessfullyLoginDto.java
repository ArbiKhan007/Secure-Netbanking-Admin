package com.example.adminservice.dto;

import com.example.adminservice.model.Admin;
import lombok.*;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SuccessfullyLoginDto {
    private String token;
    private String fullname;
}
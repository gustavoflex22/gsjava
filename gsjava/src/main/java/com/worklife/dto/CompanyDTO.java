package com.worklife.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CompanyDTO {
    private Long id;
    
    @NotBlank(message = "Nome é obrigatório")
    private String name;
    
    private String description;
    
    @Email(message = "Email inválido")
    private String email;
    
    private String phone;
    private String websiteUrl;
    private Integer employeeCount;
}

package com.worklife.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProfessionalDTO {
    private Long id;
    
    @NotBlank(message = "Nome é obrigatório")
    private String name;
    
    @Email(message = "Email inválido")
    private String email;
    
    private String phone;
    private String bio;
    private String employmentType;
    private Boolean lookingForOpportunities;
}

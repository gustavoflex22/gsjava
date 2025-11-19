package com.worklife.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OpportunityDTO {
    private Long id;
    
    @NotBlank(message = "Título é obrigatório")
    private String title;
    
    private String description;
    
    @NotNull(message = "Company ID é obrigatório")
    private Long companyId;
    
    private String employmentType;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private Boolean isRemote;
    private Boolean isInclusive;
    private String status;
}

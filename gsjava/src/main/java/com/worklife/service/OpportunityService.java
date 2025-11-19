package com.worklife.service;

import com.worklife.domain.entities.Company;
import com.worklife.domain.entities.Opportunity;
import com.worklife.domain.enums.EmploymentType;
import com.worklife.domain.enums.OpportunityStatus;
import com.worklife.dto.OpportunityDTO;
import com.worklife.exception.ResourceNotFoundException;
import com.worklife.repository.CompanyRepository;
import com.worklife.repository.OpportunityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OpportunityService {
    
    private final OpportunityRepository repository;
    private final CompanyRepository companyRepository;

    public OpportunityService(OpportunityRepository repository, CompanyRepository companyRepository) {
        this.repository = repository;
        this.companyRepository = companyRepository;
    }

    public List<Opportunity> findAll() {
        return repository.findAll();
    }

    public Opportunity findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Oportunidade não encontrada com ID: " + id));
    }

    public Opportunity create(OpportunityDTO dto) {
        Company company = companyRepository.findById(dto.getCompanyId())
            .orElseThrow(() -> new ResourceNotFoundException("Empresa não encontrada com ID: " + dto.getCompanyId()));
        
        Opportunity opportunity = new Opportunity();
        opportunity.setTitle(dto.getTitle());
        opportunity.setDescription(dto.getDescription());
        opportunity.setCompany(company);
        if (dto.getEmploymentType() != null) {
            opportunity.setEmploymentType(EmploymentType.valueOf(dto.getEmploymentType()));
        }
        opportunity.setSalaryMin(dto.getSalaryMin());
        opportunity.setSalaryMax(dto.getSalaryMax());
        opportunity.setIsRemote(dto.getIsRemote());
        opportunity.setIsInclusive(dto.getIsInclusive());
        if (dto.getStatus() != null) {
            opportunity.setStatus(OpportunityStatus.valueOf(dto.getStatus()));
        }
        return repository.save(opportunity);
    }

    public Opportunity update(Long id, OpportunityDTO dto) {
        Opportunity opportunity = findById(id);
        opportunity.setTitle(dto.getTitle());
        opportunity.setDescription(dto.getDescription());
        if (dto.getEmploymentType() != null) {
            opportunity.setEmploymentType(EmploymentType.valueOf(dto.getEmploymentType()));
        }
        opportunity.setSalaryMin(dto.getSalaryMin());
        opportunity.setSalaryMax(dto.getSalaryMax());
        opportunity.setIsRemote(dto.getIsRemote());
        opportunity.setIsInclusive(dto.getIsInclusive());
        if (dto.getStatus() != null) {
            opportunity.setStatus(OpportunityStatus.valueOf(dto.getStatus()));
        }
        return repository.save(opportunity);
    }

    public void delete(Long id) {
        Opportunity opportunity = findById(id);
        repository.delete(opportunity);
    }
}

package com.worklife.service;

import com.worklife.domain.entities.Company;
import com.worklife.dto.CompanyDTO;
import com.worklife.exception.ResourceNotFoundException;
import com.worklife.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {
    
    private final CompanyRepository repository;

    public CompanyService(CompanyRepository repository) {
        this.repository = repository;
    }

    public List<Company> findAll() {
        return repository.findAll();
    }

    public Company findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Empresa não encontrada com ID: " + id));
    }

    public Company create(CompanyDTO dto) {
        Company company = new Company();
        company.setName(dto.getName());
        company.setDescription(dto.getDescription());
        company.setWebsiteUrl(dto.getWebsiteUrl());
        company.setEmployeeCount(dto.getEmployeeCount());
        return repository.save(company);
    }

    public Company update(Long id, CompanyDTO dto) {
        Company company = findById(id);
        company.setName(dto.getName());
        company.setDescription(dto.getDescription());
        company.setWebsiteUrl(dto.getWebsiteUrl());
        company.setEmployeeCount(dto.getEmployeeCount());
        return repository.save(company);
    }

    public void delete(Long id) {
        Company company = findById(id);
        repository.delete(company);
    }
}

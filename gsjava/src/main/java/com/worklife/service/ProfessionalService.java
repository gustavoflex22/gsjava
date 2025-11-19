package com.worklife.service;

import com.worklife.domain.entities.Professional;
import com.worklife.domain.enums.EmploymentType;
import com.worklife.dto.ProfessionalDTO;
import com.worklife.exception.ResourceNotFoundException;
import com.worklife.repository.ProfessionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessionalService {
    
    private final ProfessionalRepository repository;

    public ProfessionalService(ProfessionalRepository repository) {
        this.repository = repository;
    }

    public List<Professional> findAll() {
        return repository.findAll();
    }

    public Professional findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Profissional não encontrado com ID: " + id));
    }

    public Professional create(ProfessionalDTO dto) {
        Professional professional = new Professional();
        professional.setName(dto.getName());
        professional.setBio(dto.getBio());
        if (dto.getEmploymentType() != null) {
            professional.setEmploymentType(EmploymentType.valueOf(dto.getEmploymentType()));
        }
        professional.setLookingForOpportunities(dto.getLookingForOpportunities());
        return repository.save(professional);
    }

    public Professional update(Long id, ProfessionalDTO dto) {
        Professional professional = findById(id);
        professional.setName(dto.getName());
        professional.setBio(dto.getBio());
        if (dto.getEmploymentType() != null) {
            professional.setEmploymentType(EmploymentType.valueOf(dto.getEmploymentType()));
        }
        professional.setLookingForOpportunities(dto.getLookingForOpportunities());
        return repository.save(professional);
    }

    public void delete(Long id) {
        Professional professional = findById(id);
        repository.delete(professional);
    }
}

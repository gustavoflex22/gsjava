package com.worklife.service;

import com.worklife.domain.entities.Skill;
import com.worklife.domain.enums.SkillLevel;
import com.worklife.dto.SkillDTO;
import com.worklife.exception.ResourceNotFoundException;
import com.worklife.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {
    
    private final SkillRepository repository;

    public SkillService(SkillRepository repository) {
        this.repository = repository;
    }

    public List<Skill> findAll() {
        return repository.findAll();
    }

    public Skill findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Skill não encontrada com ID: " + id));
    }

    public Skill create(SkillDTO dto) {
        Skill skill = new Skill();
        skill.setName(dto.getName());
        skill.setDescription(dto.getDescription());
        if (dto.getDifficultyLevel() != null) {
            skill.setDifficultyLevel(SkillLevel.valueOf(dto.getDifficultyLevel()));
        }
        return repository.save(skill);
    }

    public Skill update(Long id, SkillDTO dto) {
        Skill skill = findById(id);
        skill.setName(dto.getName());
        skill.setDescription(dto.getDescription());
        if (dto.getDifficultyLevel() != null) {
            skill.setDifficultyLevel(SkillLevel.valueOf(dto.getDifficultyLevel()));
        }
        return repository.save(skill);
    }

    public void delete(Long id) {
        Skill skill = findById(id);
        repository.delete(skill);
    }
}

package com.worklife.domain.entities;

import com.worklife.domain.enums.SkillLevel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "skills")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty_level")
    private SkillLevel difficultyLevel;

    @ManyToMany(mappedBy = "skills")
    private Set<Professional> professionals = new HashSet<>();

    @ManyToMany(mappedBy = "requiredSkills")
    private Set<Opportunity> opportunities = new HashSet<>();
}

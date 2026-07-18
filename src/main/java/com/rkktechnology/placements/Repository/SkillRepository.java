package com.rkktechnology.placements.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rkktechnology.placements.Entity.Skill;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {
	boolean existsBySkillNameIgnoreCase(String skillName);
	Optional<Skill> findBySkillNameIgnoreCase(String skillName);

}

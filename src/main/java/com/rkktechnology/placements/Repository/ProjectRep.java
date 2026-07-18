package com.rkktechnology.placements.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rkktechnology.placements.Entity.Academics;
import com.rkktechnology.placements.Entity.Projects;

public interface ProjectRep extends JpaRepository<Projects, Long>{
		Optional<Projects> findByStudentId(Long studentId);

	    Optional<Projects> findByStudentUserEmail(String email);

	    boolean existsByStudentId(Long studentId);

	    void deleteByStudentId(Long studentId);

		void delete(Projects projects);

}

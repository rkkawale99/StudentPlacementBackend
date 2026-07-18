package com.rkktechnology.placements.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rkktechnology.placements.Entity.Interviews;

@Repository
public interface InterviewRepository extends JpaRepository<Interviews, Long> {
	List<Interviews> findByApplicationStudentId(Long studentId);
}

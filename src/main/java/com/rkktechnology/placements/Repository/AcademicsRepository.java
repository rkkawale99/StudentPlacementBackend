package com.rkktechnology.placements.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rkktechnology.placements.Entity.Academics;

@Repository
public interface AcademicsRepository extends JpaRepository<Academics, Long> {

    Optional<Academics> findByStudentId(Long studentId);

    Optional<Academics> findByStudentUserEmail(String email);

    boolean existsByStudentId(Long studentId);

    void deleteByStudentId(Long studentId);
}
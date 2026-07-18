package com.rkktechnology.placements.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rkktechnology.placements.Entity.Application;
import com.rkktechnology.placements.Entity.Job;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByStudentId(Long studentId);

    List<Application> findByJobId(Long jobId);

    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);

     List<Application> findByJobOrderByApplicationScoreDesc(Job job);
}

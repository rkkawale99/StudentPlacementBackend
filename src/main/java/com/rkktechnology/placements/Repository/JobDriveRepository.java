package com.rkktechnology.placements.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rkktechnology.placements.Entity.Job;

@Repository
public interface JobDriveRepository extends JpaRepository<Job, Long> {
	List<Job> findByCompanyId(Long companyId);

	boolean existsById(Long Id);

}

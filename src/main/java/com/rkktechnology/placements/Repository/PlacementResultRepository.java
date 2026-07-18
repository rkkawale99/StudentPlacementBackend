package com.rkktechnology.placements.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rkktechnology.placements.Entity.PlacementResult;

@Repository
public interface PlacementResultRepository extends JpaRepository<PlacementResult, Long> {

	 Optional<PlacementResult> findByApplicationId(Long applicationId);
}

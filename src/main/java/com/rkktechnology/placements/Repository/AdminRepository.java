package com.rkktechnology.placements.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rkktechnology.placements.Entity.Admin;


public interface AdminRepository extends JpaRepository<Admin, Long>{
	boolean existsByUserId(Long userId);
	Optional<Admin> findByUserId(Long userId);
	Optional<Admin> findByUserEmail(String email);

}

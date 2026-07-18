package com.rkktechnology.placements.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rkktechnology.placements.Entity.Company;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
	   boolean existsByEmail(String email);

	    boolean existsByCompanyName(String companyName);
	    
	    Optional<Company> findByEmail(String email);
	    
	    Optional<Company> findByUserEmail(String email);

}

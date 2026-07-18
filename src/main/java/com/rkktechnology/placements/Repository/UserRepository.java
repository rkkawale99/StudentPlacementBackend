package com.rkktechnology.placements.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.rkktechnology.placements.Entity.User;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

}

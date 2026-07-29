package com.lms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lms.entities.Role;
import com.lms.entities.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, Long>{
	
	Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
    
    Integer countByRole(Role role);
    
    List<User> findByRole(Role role);

}

package com.ty.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.ModelEntity.Users;

public interface UsersRepository extends JpaRepository<Users, Long>{

	boolean existsByUsername(String username);
	
	Optional<Users> findByUsername(String username);
}

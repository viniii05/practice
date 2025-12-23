package com.tcs.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tcs.security.entity.MyUser;

@Repository
public interface UserRepository extends JpaRepository<MyUser, Long>{
	Optional<MyUser> findByUserName(String username);
}

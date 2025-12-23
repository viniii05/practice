package com.tcs.boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.boot.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
};

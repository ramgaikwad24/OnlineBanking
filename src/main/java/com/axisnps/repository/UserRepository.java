package com.axisnps.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.axisnps.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {

	User findByName(String name);

}

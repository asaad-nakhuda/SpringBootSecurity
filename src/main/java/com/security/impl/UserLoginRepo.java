package com.security.impl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.security.entity.UserLogin;

@Repository
public interface UserLoginRepo extends JpaRepository<UserLogin, Integer>{

	UserLogin findByUserName(String username);
}

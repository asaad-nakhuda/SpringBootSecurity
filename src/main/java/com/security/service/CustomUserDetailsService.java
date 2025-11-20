package com.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.security.entity.UserLogin;
import com.security.impl.UserLoginRepo;


@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	@Autowired
	private UserLoginRepo repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		UserLogin byUserName = repo.findByUserName(username);
		if (byUserName == null) {
            throw new UsernameNotFoundException("User not found");
        }
		return new UserDetailService(byUserName);
	}

}

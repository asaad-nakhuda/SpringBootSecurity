package com.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.entity.UserLogin;
import com.security.impl.UserLoginRepo;

@RestController
@RequestMapping("user")
public class SecurityController {

	@Autowired
	private UserLoginRepo repo;
	
	@Autowired
	private PasswordEncoder encoder;
	
	
	@PostMapping("/create-user")
	public ResponseEntity<String> registerNewUser(@RequestBody UserLogin user){
		if(repo.findByUserName(user.getUserName()) != null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User already exists.");
		}
		
		UserLogin login = new UserLogin();
		login.setUserName(user.getUserName());
		login.setPassword(encoder.encode(user.getPassword()));
		login.setRole(user.getRole());
		
		repo.save(login);
		return ResponseEntity.ok("User registered successfully");
		
		
	}
	
	@GetMapping("/home")
    public String home() {
        return "Welcome to the public home page!";
    }

    @GetMapping("/users")
    public String userHome() {
        return "This is the protected user page!";
    }
    
    @PreAuthorize("hasRole('Admin')")
    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "Welcome Admin!";
    }
}

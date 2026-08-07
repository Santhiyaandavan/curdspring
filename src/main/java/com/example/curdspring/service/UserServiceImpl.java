package com.example.curdspring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.curdspring.dto.LoginRequest;
import com.example.curdspring.dto.LoginResponse;
import com.example.curdspring.entity.User;
import com.example.curdspring.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public LoginResponse login(LoginRequest request) {
		User user = userRepository.findByUsernameAndPassword(request.getUsername(), request.getPassword());
		if (user != null) {
			return new LoginResponse(true, "Login Successful");
		}
		return new LoginResponse(false, "Invalid Username or Password");
	}

}

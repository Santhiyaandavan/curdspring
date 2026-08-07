package com.example.curdspring.service;

import com.example.curdspring.dto.LoginRequest;
import com.example.curdspring.dto.LoginResponse;

public interface UserService {

	LoginResponse login(LoginRequest request);

}

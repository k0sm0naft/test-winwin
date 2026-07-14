package com.example.authapi.service;

import com.example.authapi.dto.LoginRequest;
import com.example.authapi.dto.LoginResponse;
import com.example.authapi.dto.RegisterRequest;

public interface UserService {

  void register(RegisterRequest request);

  LoginResponse login(LoginRequest request);
}

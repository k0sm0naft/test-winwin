package com.example.authapi.controller;

import com.example.authapi.dto.LoginRequest;
import com.example.authapi.dto.LoginResponse;
import com.example.authapi.dto.RegisterRequest;
import com.example.authapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

  private final UserService userService;

  @ResponseStatus(CREATED)
  @PostMapping("/register")
  public void register(@Valid @RequestBody RegisterRequest request) {
    userService.register(request);
  }

  @PostMapping("/login")
  public LoginResponse login(@Valid @RequestBody LoginRequest request) {
    return userService.login(request);
  }
}

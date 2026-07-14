package com.example.authapi.service;

import com.example.authapi.dto.ProcessResponse;

public interface ProcessService {

  ProcessResponse process(String email, String text);
}

package com.example.dataapi.controller;

import com.example.dataapi.dto.TransformRequest;
import com.example.dataapi.dto.TransformResponse;
import com.example.dataapi.service.TransformService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TransformController {

  private final TransformService transformService;

  @PostMapping("/transform")
  public TransformResponse transform(@Valid @RequestBody TransformRequest request) {
    return transformService.transform(request);
  }
}

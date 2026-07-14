package com.example.dataapi.service;

import com.example.dataapi.dto.TransformRequest;
import com.example.dataapi.dto.TransformResponse;
import org.springframework.stereotype.Service;

@Service
public class TransformServiceImpl implements TransformService {

  @Override
  public TransformResponse transform(TransformRequest transformRequest) {
    String result = new StringBuilder(transformRequest.text())
        .reverse()
        .toString()
        .toUpperCase();

    return new TransformResponse(result);
  }
}

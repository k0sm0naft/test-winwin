package com.example.dataapi.service;

import com.example.dataapi.dto.TransformRequest;
import com.example.dataapi.dto.TransformResponse;

public interface TransformService {

  TransformResponse transform(TransformRequest transformRequest);
}

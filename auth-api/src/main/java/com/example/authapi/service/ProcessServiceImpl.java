package com.example.authapi.service;

import com.example.authapi.dto.ProcessRequest;
import com.example.authapi.dto.ProcessResponse;
import com.example.authapi.entity.ProcessingLog;
import com.example.authapi.repository.ProcessingLogRepository;
import com.example.authapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Service
@RequiredArgsConstructor
public class ProcessServiceImpl implements ProcessService {

  public static final String API_PATH = "/api/transform";
  public static final String INTERNAL_TOKEN_HEADER = "X-Internal-Token";

  private final ProcessingLogRepository processingLogRepository;
  private final UserRepository userRepository;
  private final RestTemplate restTemplate;

  @Value("${internal.token}")
  private String internalToken;

  @Value("${data-api.url}")
  private String dataApiUrl;

  @Override
  public ProcessResponse process(String email, String text) {
    var user = userRepository.findByEmail(email)
        .orElseThrow(() -> new IllegalArgumentException("User not found"));

    HttpHeaders headers = new HttpHeaders();
    headers.set(INTERNAL_TOKEN_HEADER, internalToken);
    headers.setContentType(APPLICATION_JSON);

    ProcessResponse response = restTemplate.postForObject(
        dataApiUrl + API_PATH,
        new HttpEntity<>(new ProcessRequest(text), headers),
        ProcessResponse.class
    );

    assert response != null;
    processingLogRepository.save(
        new ProcessingLog(user.getId(), text, response.result()));

    return response;
  }
}

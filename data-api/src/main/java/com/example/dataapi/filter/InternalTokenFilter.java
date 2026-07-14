package com.example.dataapi.filter;

import com.example.dataapi.dto.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Component
@RequiredArgsConstructor
public class InternalTokenFilter extends OncePerRequestFilter {

  private static final String HEADER = "X-Internal-Token";
  private final ObjectMapper objectMapper;

  @Value("${internal.token}")
  private String validToken;

  @Override
  protected void doFilterInternal(
      HttpServletRequest request,
      @NonNull HttpServletResponse response,
      @NonNull FilterChain filterChain
  ) throws ServletException, IOException {

    String token = request.getHeader(HEADER);

    if (!validToken.equals(token)) {
      response.setStatus(FORBIDDEN.value());
      response.setContentType(APPLICATION_JSON_VALUE);
      objectMapper.writeValue(
          response.getOutputStream(),
          new ErrorResponse(403, "Forbidden", "Invalid or missing X-Internal-Token")
      );

      return;
    }

    filterChain.doFilter(request, response);
  }
}

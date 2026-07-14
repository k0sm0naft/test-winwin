package com.example.authapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "processing_log")
@NoArgsConstructor
public class ProcessingLog {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false)
  private UUID userId;

  @Column(nullable = false)
  private String inputText;

  @Column(nullable = false)
  private String outputText;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  public ProcessingLog(UUID userId, String inputText, String outputText) {
    this.userId = userId;
    this.inputText = inputText;
    this.outputText = outputText;
    this.createdAt = LocalDateTime.now();
  }

}

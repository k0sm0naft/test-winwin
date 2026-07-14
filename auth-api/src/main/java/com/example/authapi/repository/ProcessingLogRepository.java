package com.example.authapi.repository;

import com.example.authapi.entity.ProcessingLog;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessingLogRepository extends JpaRepository<ProcessingLog, UUID> {

}

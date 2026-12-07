
package com.example.authapi.repository;

import com.example.authapi.entity.ProcessingLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProcessingLogRepository extends JpaRepository<ProcessingLog, UUID> {

    List<ProcessingLog> findByUserId(UUID userId);
}


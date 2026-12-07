package com.example.authapi.service;

import com.example.authapi.dto.ProcessResponse;
import com.example.authapi.entity.ProcessingLog;
import com.example.authapi.entity.User;
import com.example.authapi.repository.ProcessingLogRepository;
import com.example.authapi.repository.UserRepository;

import org.springframework.stereotype.Service;

@Service
public class ProcessingService {

    private final UserRepository userRepository;
    private final ProcessingLogRepository processingLogRepository;
    private final DataApiClient dataApiClient;

    public ProcessingService(
            UserRepository userRepository,
            ProcessingLogRepository processingLogRepository,
            DataApiClient dataApiClient) {

        this.userRepository = userRepository;
        this.processingLogRepository = processingLogRepository;
        this.dataApiClient = dataApiClient;
    }

    public ProcessResponse process(String email, String text) {

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        ProcessResponse response = dataApiClient.transform(text);

        ProcessingLog log = new ProcessingLog(
                user.getId(),
                text,
                response.getResult());

        processingLogRepository.save(log);

        return response;
    }
}
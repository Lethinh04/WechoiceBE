package com.example.wechoicebe.service;

import com.example.wechoicebe.dto.CountdownDTO;
import com.example.wechoicebe.entity.ProjectConfig;
import com.example.wechoicebe.repository.ProjectConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProjectConfigService {

    private final ProjectConfigRepository repository;

    public CountdownDTO getCountdown() {

        ProjectConfig config = repository
                .findTopByOrderByCreatedAtDesc()
                .orElseThrow(() ->
                        new RuntimeException("Project config not initialized"));

        LocalDateTime now = LocalDateTime.now();

        String status;
        long remainingMillis = 0;

        if (now.isBefore(config.getVoteStart())) {
            status = "UPCOMING";
            remainingMillis =
                    Duration.between(now, config.getVoteStart()).toMillis();

        } else if (now.isAfter(config.getVoteEnd())) {
            status = "CLOSED";

        } else {
            status = "OPEN";
            remainingMillis =
                    Duration.between(now, config.getVoteEnd()).toMillis();
        }

        return new CountdownDTO(
                config.getVoteStart(),
                config.getVoteEnd(),
                status,
                remainingMillis
        );
    }
}


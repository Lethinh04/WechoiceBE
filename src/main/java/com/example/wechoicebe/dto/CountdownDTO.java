package com.example.wechoicebe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class CountdownDTO {
    private LocalDateTime voteStart;
    private LocalDateTime voteEnd;
    private String status;       // UPCOMING | OPEN | CLOSED
    private long remainingMillis;
}


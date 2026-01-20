package com.example.wechoicebe.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "project_config")
@Getter @Setter
public class ProjectConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime voteStart;
    private LocalDateTime voteEnd;

    private LocalDateTime createdAt;
}

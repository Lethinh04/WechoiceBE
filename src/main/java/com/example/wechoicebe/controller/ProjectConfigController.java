package com.example.wechoicebe.controller;

import com.example.wechoicebe.dto.CountdownDTO;
import com.example.wechoicebe.service.ProjectConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/config")
@RequiredArgsConstructor
@CrossOrigin
public class ProjectConfigController {

    private final ProjectConfigService service;

    @GetMapping("/countdown")
    public CountdownDTO getCountdown() {
        return service.getCountdown();
    }
}


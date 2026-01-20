package com.example.wechoicebe.controller;


import com.example.wechoicebe.entity.Nominee;
import com.example.wechoicebe.service.NomineeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nominees")
@RequiredArgsConstructor
@CrossOrigin
public class NomineeController {

    private final NomineeService nomineeService;

    // 🔹 Tất cả nominees
    @GetMapping
    public List<Nominee> getAll() {
        return nomineeService.getAllApproved();
    }

    // 🔹 Nominees theo category
    @GetMapping("/category/{categoryId}")
    public List<Nominee> getByCategory(@PathVariable Long categoryId) {
        return nomineeService.getByCategory(categoryId);
    }
}


package com.example.wechoicebe.service;

import com.example.wechoicebe.entity.Nominee;
import com.example.wechoicebe.repository.NomineeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NomineeService {

    private final NomineeRepository nomineeRepository;

    public List<Nominee> getAllApproved() {
        return nomineeRepository.findByStatus("APPROVED");
    }

    public List<Nominee> getByCategory(Long categoryId) {
        return nomineeRepository.findByCategoryIdAndStatus(categoryId, "APPROVED");
    }
}

package com.example.wechoicebe.repository;

import com.example.wechoicebe.entity.Nominee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NomineeRepository extends JpaRepository<Nominee, Long> {
    List<Nominee> findByStatus(String status);
    List<Nominee> findByCategoryIdAndStatus(Long categoryId, String status);
}


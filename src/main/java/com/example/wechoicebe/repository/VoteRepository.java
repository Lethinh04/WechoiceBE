package com.example.wechoicebe.repository;

import com.example.wechoicebe.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    boolean existsByUserIdAndCategoryId(Long userId, Long categoryId);
}


package com.example.wechoicebe.service;

import com.example.wechoicebe.entity.Nominee;
import com.example.wechoicebe.entity.Vote;
import com.example.wechoicebe.repository.CategoryRepository;
import com.example.wechoicebe.repository.NomineeRepository;
import com.example.wechoicebe.repository.UserRepository;
import com.example.wechoicebe.repository.VoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VoteService {

    private final VoteRepository voteRepository;
    private final UserRepository userRepository;
    private final NomineeRepository nomineeRepository;
    private final CategoryRepository categoryRepository;

    public void vote(Long userId, Long nomineeId) {

        Nominee nominee = nomineeRepository.findById(nomineeId)
                .orElseThrow();

        if (voteRepository.existsByUserIdAndCategoryId(
                userId, nominee.getCategory().getId())) {
            throw new RuntimeException("Bạn đã vote hạng mục này rồi");
        }

        Vote vote = new Vote();
        vote.setUser(userRepository.findById(userId).orElseThrow());
        vote.setNominee(nominee);
        vote.setCategory(nominee.getCategory());
        vote.setCreatedAt(LocalDateTime.now());

        voteRepository.save(vote);
    }
}


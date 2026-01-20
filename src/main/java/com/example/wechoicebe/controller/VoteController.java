package com.example.wechoicebe.controller;

import com.example.wechoicebe.service.VoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/votes")
@RequiredArgsConstructor
@CrossOrigin
public class VoteController {

    private final VoteService voteService;

    @PostMapping
    public ResponseEntity<?> vote(
            @RequestParam Long userId,
            @RequestParam Long nomineeId) {

        voteService.vote(userId, nomineeId);
        return ResponseEntity.ok("Vote thành công");
    }
}


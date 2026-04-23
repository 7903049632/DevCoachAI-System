package com.devcoach.server.controller;

import com.devcoach.server.model.CodeSubmission;
import com.devcoach.server.service.CompareService;
import com.devcoach.server.repository.CodeSubmissionRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CompareController {

    private final CompareService compareService;
    private final CodeSubmissionRepository repository;

    public CompareController(CompareService compareService,
                             CodeSubmissionRepository repository) {
        this.compareService = compareService;
        this.repository = repository;
    }

    @PostMapping("/compare")
    public Map<String, Object> compareCode(@RequestBody Map<String, String> body) {
        return compareService.compareCode(
                body.get("oldCode"),
                body.get("newCode")
        );
    }

    @GetMapping("/history")
    public List<CodeSubmission> getHistory() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "timestamp"));
    }
}
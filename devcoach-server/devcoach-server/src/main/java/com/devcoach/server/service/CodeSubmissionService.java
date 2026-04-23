package com.devcoach.server.service;

import com.devcoach.server.model.CodeSubmission;
import com.devcoach.server.repository.CodeSubmissionRepository;
import org.springframework.stereotype.Service;

@Service
public class CodeSubmissionService {

    private final CodeSubmissionRepository repository;

    public CodeSubmissionService(CodeSubmissionRepository repository) {
        this.repository = repository;
    }

    // Save submission
    public CodeSubmission saveSubmission(String code, String type) {
        CodeSubmission submission = new CodeSubmission();
        submission.setCode(code);
        submission.setType(type);
        return repository.save(submission);
    }
}
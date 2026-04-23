package com.devcoach.server.service;

import com.devcoach.server.model.CodeSubmission;
import com.devcoach.server.repository.CodeSubmissionRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class HistoryService {

    private final CodeSubmissionRepository repository;

    public HistoryService(CodeSubmissionRepository repository) {
        this.repository = repository;
    }

    // 🔥 Get ALL history (latest first)
    public List<CodeSubmission> getAllHistory() {
        List<CodeSubmission> list = repository.findAll();

        // sort by timestamp DESC
        list.sort(Comparator.comparing(CodeSubmission::getTimestamp).reversed());

        return list;
    }

    // 🔍 Filter by type (analyze / compare)
    public List<CodeSubmission> getByType(String type) {
        List<CodeSubmission> list = repository.findByType(type);

        list.sort(Comparator.comparing(CodeSubmission::getTimestamp).reversed());

        return list;
    }
}
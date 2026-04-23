package com.devcoach.server.repository;

import com.devcoach.server.model.CodeSubmission;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CodeSubmissionRepository extends MongoRepository<CodeSubmission, String> {

    // 🔍 filter by type
    List<CodeSubmission> findByType(String type);

    // 🔎 search keyword in code
    List<CodeSubmission> findByCodeContaining(String keyword);
}
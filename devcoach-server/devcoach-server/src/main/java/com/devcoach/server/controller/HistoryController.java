package com.devcoach.server.controller;

import com.devcoach.server.model.CodeSubmission;
import com.devcoach.server.service.HistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/history")
public class HistoryController {

    private final HistoryService historyService;

    public HistoryController(HistoryService historyService) {
        this.historyService = historyService;
    }

    // 🔥 Get ALL history
    @GetMapping
    public List<CodeSubmission> getAllHistory() {
        return historyService.getAllHistory();
    }

    // 🔍 Filter by type
    @GetMapping("/type/{type}")
    public List<CodeSubmission> getByType(@PathVariable String type) {
        return historyService.getByType(type);
    }
}
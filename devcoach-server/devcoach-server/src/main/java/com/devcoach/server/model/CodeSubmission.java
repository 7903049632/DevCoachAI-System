package com.devcoach.server.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "code_submissions") // 🔥 IMPORTANT
public class CodeSubmission {

    @Id
    private String id;

    private String type;
    private String code;
    private String oldCode;
    private String newCode;

    private int oldScore;
    private int newScore;
    private int improvement;

    private Object response;

    private long timestamp; // 🔥 use long

    // Constructor (for debug)
    public CodeSubmission() {
        System.out.println("🔥 NEW CodeSubmission LOADED");
    }

    // Getters & Setters
    public String getId() { return id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getOldCode() { return oldCode; }
    public void setOldCode(String oldCode) { this.oldCode = oldCode; }

    public String getNewCode() { return newCode; }
    public void setNewCode(String newCode) { this.newCode = newCode; }

    public int getOldScore() { return oldScore; }
    public void setOldScore(int oldScore) { this.oldScore = oldScore; }

    public int getNewScore() { return newScore; }
    public void setNewScore(int newScore) { this.newScore = newScore; }

    public int getImprovement() { return improvement; }
    public void setImprovement(int improvement) { this.improvement = improvement; }

    public Object getResponse() { return response; }
    public void setResponse(Object response) { this.response = response; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
package com.devcoach.server.model;

public class CompareRequest {
    private String oldCode;
    private String newCode;

    // getters and setters
    public String getOldCode() { return oldCode; }
    public void setOldCode(String oldCode) { this.oldCode = oldCode; }
    public String getNewCode() { return newCode; }
    public void setNewCode(String newCode) { this.newCode = newCode; }
}
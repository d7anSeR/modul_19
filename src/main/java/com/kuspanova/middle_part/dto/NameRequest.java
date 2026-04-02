package com.kuspanova.middle_part.dto;

public class NameRequest {
    private String name;

    public NameRequest(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

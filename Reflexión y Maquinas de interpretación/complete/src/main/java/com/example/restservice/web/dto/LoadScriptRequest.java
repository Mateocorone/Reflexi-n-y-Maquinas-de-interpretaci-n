package com.example.restservice.web.dto;

import jakarta.validation.constraints.NotBlank;

public class LoadScriptRequest {
    @NotBlank
    private String source;

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
}

package com.example.restservice.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;

public class CreateShapeRequest {
    @NotBlank
    private String type;                 // "Circle" | "Rectangle" | "Triangle" | "Pentagon" (Groovy)
    @NotNull
    private Map<String, Object> params;  // e.g. { "radio": 5 }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Map<String, Object> getParams() { return params; }
    public void setParams(Map<String, Object> params) { this.params = params; }
}

package com.example.restservice.web;

import com.example.restservice.runtime.GroovyPluginService;
import com.example.restservice.web.dto.LoadScriptRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/plugins")
public class PluginController {
    private final GroovyPluginService groovy;

    public PluginController(GroovyPluginService groovy) { this.groovy = groovy; }

    @PostMapping("/groovy")
    public ResponseEntity<String> load(@Valid @RequestBody LoadScriptRequest req) throws Exception {
        String name = groovy.load(req.getSource());
        return ResponseEntity.ok("Loaded: " + name);
    }
}

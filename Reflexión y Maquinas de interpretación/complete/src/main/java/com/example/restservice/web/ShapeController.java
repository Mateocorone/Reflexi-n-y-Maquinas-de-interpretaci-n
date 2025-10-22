package com.example.restservice.web;

import com.example.restservice.domain.IShape;
import com.example.restservice.runtime.ShapeFactory;
import com.example.restservice.web.dto.CreateShapeRequest;
import com.example.restservice.web.dto.CreateShapeResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shapes")
public class ShapeController {
    private final ShapeFactory factory;

    public ShapeController(ShapeFactory factory) { this.factory = factory; }

    @GetMapping("/ping")
    public String ping() { return "pong"; }

    @PostMapping("/compute")
    public ResponseEntity<CreateShapeResponse> compute(@Valid @RequestBody CreateShapeRequest req) {
        IShape s = factory.create(req.getType(), req.getParams());
        return ResponseEntity.ok(new CreateShapeResponse(s.nombre(), s.area(), s.perimetro()));
    }
}

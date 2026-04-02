package com.kuspanova.middle_part.controller;

import com.kuspanova.middle_part.dto.NameRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Controller {

    @PostMapping("/hello")
    ResponseEntity<String> hello(@RequestBody NameRequest request) {
        return ResponseEntity.ok("Привет, " + request.getName() + "!");
    }
}
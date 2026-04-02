package com.kuspanova.middle_part_third;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {
    @GetMapping("/{id}")
    ResponseEntity<Long> getId(@PathVariable Long id) {
        return new ResponseEntity<>(id, HttpStatus.OK);
    }
}

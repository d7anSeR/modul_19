package com.kuspanova.middle_part_second;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ClockController {
    @Autowired
    ClockShower clockShower;

    @GetMapping("/showtime")
    public ResponseEntity<String> sendUser() {
        String time = clockShower.showTime();
        return new ResponseEntity<>(time, HttpStatus.OK);
    }
}

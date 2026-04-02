package com.kuspanova.middle_part_second;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClockShower {

    @Autowired
    Clock clock;

    public String showTime(){
        return clock.showTime();
    }
}
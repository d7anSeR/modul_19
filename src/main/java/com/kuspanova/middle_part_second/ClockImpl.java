package com.kuspanova.middle_part_second;

import org.springframework.stereotype.Component;

@Component
public class ClockImpl implements Clock{
    @Override
    public String showTime() {
        return String.valueOf(System.currentTimeMillis());
    }
}

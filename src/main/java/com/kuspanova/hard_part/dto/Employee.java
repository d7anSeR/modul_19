package com.kuspanova.hard_part.dto;

import org.springframework.web.bind.annotation.RequestBody;

public class Employee {
    public Employee(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }
    public Employee() {}

    private String name;
    private String surname;

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }
}

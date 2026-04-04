package com.kuspanova.hard_part;

public class EmployeeEntity {
    public EmployeeEntity(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }
    public EmployeeEntity() {}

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

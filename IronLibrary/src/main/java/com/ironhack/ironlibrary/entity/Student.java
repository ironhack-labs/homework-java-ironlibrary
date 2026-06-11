package com.ironhack.ironlibrary.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "students")
public class Student {
    @Id
    private String usn;

    private String name;

    public Student(String usn, String name) {
        this.usn = usn;
        this.name = name;
    }

    public Student() {
    }
}
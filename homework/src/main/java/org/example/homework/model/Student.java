package org.example.homework.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student")
public class Student {
    @Id
    private String usn;
    @Column(nullable = false,length=100)
    private String name;
    public Student(String usn, String name){
        this.usn=usn;
        this.name=name;
    }
    public Student(){}

    public void setName(String name) {
        this.name = name;
    }

    public String getUsn() {
        return usn;
    }

    public String getName() {
        return name;
    }

    public void setUsn(String usn) {
        this.usn = usn;
    }
}

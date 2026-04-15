package az.library.iron.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
public class Student {


    @Id
    private String usn;

    private String name;

    private String faculty;


    @OneToOne(mappedBy = "issue_student")
    @JoinColumn
    private Issue issues; 

    public Student(String usn, String name) {
        this.usn = usn;
        this.name = name;
    }


}

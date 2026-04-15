package az.library.iron.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "issues")
@Getter
@Setter
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer issueId;

    private String issueDate;
    private String returnData;

    //owning side

    @OneToOne
    @JoinColumn(name = "usn", referencedColumnName = "usn")
    private Student issueStudent; 

    @OneToOne
    @JoinColumn(name = "isbn", referencedColumnName = "isbn")
    private Book issueBook;



    public Issue(String issueDate, String returnData, Student issueStudent, Book issueBook) {
        this.issueDate = issueDate;
        this.returnData = returnData;
        this.issueStudent = issueStudent;
        this.issueBook = issueBook;
    }


}

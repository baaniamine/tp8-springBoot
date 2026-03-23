package ma.fst.studentapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    // Uses the database auto-increment strategy for primary keys.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // This column is required at the database level.
    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    // Email must stay unique to avoid duplicate student records.
    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String major;

    @Column(nullable = false)
    private Integer age;

    // Required by JPA when hydrating entities from the database.
    public Student() {
    }

    public Student(Long id, String firstName, String lastName, String email, String major, Integer age) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.major = major;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}

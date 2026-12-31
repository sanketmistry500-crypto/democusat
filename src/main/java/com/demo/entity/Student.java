
package com.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(unique = true)
    private String email;

    private double marks;

    @Transient
    private String grade;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(String name, String email, double marks) {
        this.name = name;
        this.email = email;
        this.marks = marks;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @PrePersist
    public void beforeInsert() {
        System.out.println("Student is going to be inserted...");
    }

    @PostPersist
    public void afterInsert() {
        System.out.println("Student inserted Successfully...");
    }

    @Override
    public String toString() {
        return "Student [id=" + id
                + ", name=" + name
                + ", email=" + email
                + ", marks=" + marks
                + ", grade=" + grade + "]";
    }
}

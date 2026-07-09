package com.student.entity;

import com.student.enums.Gender;
import com.student.entity.Course;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "stu_table")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String state;

    @Column(name = "mob_number", nullable = false, unique = true)
    private String mobileNumber;

    @Column(name = "email_id", nullable = false, unique = true)
    private String emailId;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "course_id")
    private Course course;

    public Student() {
    }
}
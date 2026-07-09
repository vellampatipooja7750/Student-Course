package com.student.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "course_table")

public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private int courseId;

    @Column(name = "course_name")
    private String courseName;

    @Column(name =  "enroll_date")
    private LocalDate enrollDate;

    @Column(name = "course_type")
    private String courseType;

    @Column(name = "grade")
    private String grade;
    public Course(){

    }
}
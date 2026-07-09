package com.student.dto;

import java.time.LocalDate;

public class CourseDTO {
    private int course_id;
    private String course_name;
    private LocalDate enroll_date;
    private String Course_type;
    private String grade;

    public int getCourse_id() {
        return course_id;
    }

    public void setCourse_id(int course_id) {
        this.course_id = course_id;
    }

    public String getCourse_name() {
        return course_name;
    }

    public void setCourse_name(String course_name) {
        this.course_name = course_name;
    }

    public LocalDate getEnroll_date() {
        return enroll_date;
    }

    public void setEnroll_date(LocalDate enroll_date) {
        this.enroll_date = enroll_date;
    }

    public String getCourse_type() {
        return Course_type;
    }

    public void setCourse_type(String course_type) {
        Course_type = course_type;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "CourseDTO{" +
                "course_id=" + course_id +
                ", course_name='" + course_name + '\'' +
                ", enroll_date=" + enroll_date +
                ", Course_type='" + Course_type + '\'' +
                ", grade='" + grade + '\'' +
                '}';
    }
}
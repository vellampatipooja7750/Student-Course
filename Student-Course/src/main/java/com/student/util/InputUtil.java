package com.student.util;

import java.time.LocalDate;
import java.util.Scanner;

import com.student.entity.Course;
import com.student.entity.Student;
import com.student.enums.Gender;

public class InputUtil {

    private static final Scanner sc = new Scanner(System.in);

    public static Student getStudentInput() {

        Student student = new Student();

        System.out.print("Enter First Name : ");
        student.setFirstName(sc.nextLine());

        System.out.print("Enter Last Name : ");
        student.setLastName(sc.nextLine());

        System.out.print("Enter Gender (MALE/FEMALE) : ");
        student.setGender(Gender.valueOf(sc.nextLine().toUpperCase()));

        System.out.print("Enter City : ");
        student.setCity(sc.nextLine());

        System.out.print("Enter State : ");
        student.setState(sc.nextLine());

        System.out.print("Enter Mobile Number : ");
        student.setMobileNumber(sc.nextLine());

        System.out.print("Enter Email : ");
        student.setEmailId(sc.nextLine());

        Course course = new Course();

        System.out.print("Enter Course Name : ");
        course.setCourseName(sc.nextLine());

        System.out.print("Enter Course Type : ");
        course.setCourseType(sc.nextLine());

        System.out.print("Enter Grade : ");
        course.setGrade(sc.nextLine());

        course.setEnrollDate(LocalDate.now());

        student.setCourse(course);

        return student;
    }
}
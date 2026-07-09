package com.student.util;

import com.student.dto.StudentDTO;
import com.student.entity.Student;

public class MapperUtil {

    public static Student mapToEntity(Student dto) {
        Student student = new Student();
        student.setId(dto.getId());
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setGender(dto.getGender());
        student.setCity(dto.getCity());
        student.setState(dto.getState());
        student.setMobileNumber(String.valueOf(dto.getMobileNumber()));
        student.setEmailId(dto.getEmailId());
        student.setCourse(dto.getCourse());
        return student;
    }

    public static StudentDTO mapToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setGender(student.getGender());
        dto.setCity(student.getCity());
        dto.setState(student.getState());
        dto.setMobileNumber(String.valueOf(Integer.parseInt(student.getMobileNumber())));
        dto.setEmailId(student.getEmailId());
        dto.setCourse(student.getCourse());

        return dto;
    }
}
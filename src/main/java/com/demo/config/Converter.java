package com.demo.config;

import com.demo.dto.StudentDto;
import com.demo.entity.Student;
import lombok.Builder;

@Builder
public class Converter {
    public static StudentDto entity_to_dto(Student student){
        return StudentDto.builder()
                .roll(student.getRoll())
                .name(student.getName())
                .email(student.getEmail())
                .college(student.getCollege())
                .mobile(student.getMobile())
                .build();
    }

    public static Student dto_to_entity(StudentDto studentdto){
        return Student.builder()
                .roll(studentdto.getRoll())
                .name(studentdto.getName())
                .email(studentdto.getEmail())
                .college(studentdto.getCollege())
                .mobile(studentdto.getMobile())
                .build();
    }
}

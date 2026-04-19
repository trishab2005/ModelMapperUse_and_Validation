package com.demo.service;

import com.demo.dto.StudentDto;

import java.util.List;

public interface StudentService {
    public StudentDto addStudent(StudentDto studentDto);
    List<StudentDto> getAllStudents();
}

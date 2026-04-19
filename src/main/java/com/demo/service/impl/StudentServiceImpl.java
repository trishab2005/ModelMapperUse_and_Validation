package com.demo.service.impl;

import com.demo.config.Converter;
import com.demo.dto.StudentDto;
import com.demo.entity.Student;
import com.demo.repository.StudentRepository;
import com.demo.service.StudentService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private ModelMapper modelMapper;


    @Override
    public StudentDto addStudent(StudentDto studentDto) {
        //return Converter.entity_to_dto(studentRepository.save(Converter.dto_to_entity(studentDto)));
//        Student student= modelMapper.map(studentDto,Student.class);
//        Student s1=studentRepository.save(student);
//        StudentDto std1=modelMapper.map(s1,StudentDto.class);
//        return std1;

        return modelMapper.map(studentRepository.save(modelMapper.map(studentDto,Student.class)),StudentDto.class);
    }

    @Override
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll().stream().map(e->modelMapper.map(e,StudentDto.class)).toList();
    }
}

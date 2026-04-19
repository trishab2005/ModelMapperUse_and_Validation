package com.demo.controller;

import com.demo.dto.StudentDto;
import com.demo.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@AllArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@RequestBody StudentDto studentDto)
    {
        return ResponseEntity.ok(studentService.addStudent(studentDto));
    }
    @GetMapping
    public ResponseEntity<List<StudentDto>> getAll()
    {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("uem")
    public ResponseEntity<List<StudentDto>> getAll_UEM()
    {
        return ResponseEntity.ok(studentService.getAllStudents().stream().filter(w->w.getCollege().equalsIgnoreCase("uem")).toList());
    }

    @GetMapping("{college}")
    public ResponseEntity<List<StudentDto>> getAll_AnyCollge(@PathVariable String college)
    {
        return ResponseEntity.ok(studentService.getAllStudents().stream().filter(w->w.getCollege().equalsIgnoreCase(college)).toList());
    }

    @GetMapping("ok-list")
    public ResponseEntity<List<StudentDto>> getAll_AnyCollge2(@RequestParam(defaultValue = "uem", required = false) String col) {
        return ResponseEntity.ok(studentService.getAllStudents().stream().filter(w -> w.getCollege().equalsIgnoreCase(col)).toList());
    }

    @GetMapping("ok-array")
    public ResponseEntity<StudentDto[]> getAll_AnyCollge3(@RequestParam(defaultValue = "uem", required = false) String col) {
        List<StudentDto> ld = studentService.getAllStudents().stream().filter(w -> w.getCollege().equalsIgnoreCase(col)).toList();
        StudentDto ar[] = ld.toArray(StudentDto[]::new);
        return ResponseEntity.ok(ar);
    }
}
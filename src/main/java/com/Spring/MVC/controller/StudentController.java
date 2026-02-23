package com.Spring.MVC.controller;

// All APIs
//Handles HTTP request
//Uses @Controller or @RestController
//Communication with service layer

import com.Spring.MVC.dto.AddStudentDto;
import com.Spring.MVC.dto.StudentDto;
import com.Spring.MVC.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    public final StudentService studentService;

    //POST API to insert student
    @GetMapping("")
    public ResponseEntity<List<StudentDto>> getAllStudent(){

        return ResponseEntity.ok(studentService.getAllStudent());

    }

    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@RequestBody AddStudentDto addStudentDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable long id,@RequestBody AddStudentDto addStudentDto){
        return ResponseEntity.ok(studentService.updateStudent(id,addStudentDto));
    }
}

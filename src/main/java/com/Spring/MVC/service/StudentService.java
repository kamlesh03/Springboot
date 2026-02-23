package com.Spring.MVC.service;

import com.Spring.MVC.dto.AddStudentDto;
import com.Spring.MVC.dto.StudentDto;

import java.util.List;

public interface StudentService {
//    StudentDto createStudent(StudentDto studentDto);

    List<StudentDto> getAllStudent();

    StudentDto createNewStudent(AddStudentDto addStudentDto);

    void deleteStudent(long id);

    StudentDto updateStudent(long id, AddStudentDto addStudentDto);

}

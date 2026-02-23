package com.Spring.MVC.service.impl;

import com.Spring.MVC.dto.AddStudentDto;
import com.Spring.MVC.dto.StudentDto;
import com.Spring.MVC.entity.Student;
import com.Spring.MVC.repository.StudentRepository;
import com.Spring.MVC.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;


    @Override
    public List<StudentDto> getAllStudent() {

        return studentRepository.findAll()
                .stream()
                .map(student -> modelMapper.map(student,StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto createNewStudent(AddStudentDto addStudentDto) {
        Student newStudent=modelMapper.map(addStudentDto,Student.class);
        Student student=studentRepository.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudent(long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exites by id...!"+id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(long id, AddStudentDto addStudentDto) {
        Student student=studentRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: "+id));
        modelMapper.map(addStudentDto,student);

        student=studentRepository.save(student);
        return modelMapper.map(student,StudentDto.class);
    }
}

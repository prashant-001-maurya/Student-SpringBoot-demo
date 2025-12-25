package com.Prashant.RestAPIs.Service.impl;

import com.Prashant.RestAPIs.DTO.AddStudentRequestDto;
import com.Prashant.RestAPIs.DTO.StudentDTO;
import com.Prashant.RestAPIs.Entity.Student;
import com.Prashant.RestAPIs.Repository.StudentRepo;
import com.Prashant.RestAPIs.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceimpl implements StudentService {
    private final StudentRepo studentRepo;
    private final ModelMapper modelMapper;


    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students=studentRepo.findAll();
            return students
                .stream()
                .map(student -> new StudentDTO(student.getId(),student.getName(),student.getEmail()))
                .toList();

    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with Id " + id));
         return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public StudentDTO createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent=modelMapper.map(addStudentRequestDto,Student.class);
        Student student=studentRepo.save(newStudent);
        return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if (!studentRepo.existsById(id)){
            throw new IllegalArgumentException("Student Not Exist by id"+id);
        }
        studentRepo.deleteById(id);
    }

    @Override
    public StudentDTO updateAStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with Id " + id));
        modelMapper.map(addStudentRequestDto,student);
        student=studentRepo.save(student);
        return modelMapper.map(student,StudentDTO.class);
    }

}

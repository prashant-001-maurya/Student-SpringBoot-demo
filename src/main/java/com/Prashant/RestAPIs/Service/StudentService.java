package com.Prashant.RestAPIs.Service;

import com.Prashant.RestAPIs.DTO.AddStudentRequestDto;
import com.Prashant.RestAPIs.DTO.StudentDTO;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface StudentService {

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(Long id);

     StudentDTO createNewStudent(AddStudentRequestDto addStudentRequestDto);


    void deleteStudentById(Long id);

    StudentDTO updateAStudent(Long id, AddStudentRequestDto addStudentRequestDto);
}

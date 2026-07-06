package com.ty.service;

import org.springframework.data.domain.Page;

import com.ty.dto.StudentDTO;

public interface StudentService {

	boolean existsByEmailIgnoreCase(String email);

	StudentDTO createStudent(StudentDTO studentDTO);
	
	Page<StudentDTO> getStudents(int page, int size);
	
	StudentDTO getStudentById(Long id);
}

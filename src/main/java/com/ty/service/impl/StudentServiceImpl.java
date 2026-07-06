package com.ty.service.impl;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ty.ModelEntity.Students;
import com.ty.dto.StudentDTO;
import com.ty.repository.StudentRepository;
import org.springframework.data.domain.Page;
import com.ty.service.StudentService;

@Service
@Transactional
public class StudentServiceImpl implements StudentService{
	
	private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);
	
	private final StudentRepository studentRepository;
	private final ModelMapper mapper;
	
	public StudentServiceImpl(StudentRepository studentRepository, ModelMapper mapper) {
		this.studentRepository = studentRepository;
		this.mapper = mapper;
	}

	@Override
	public boolean existsByEmailIgnoreCase(String email) {
		log.info("email from create student");
		return studentRepository.existsByEmailIgnoreCase(email);
	}

	@Override
	public StudentDTO createStudent(StudentDTO studentDTO) {
		log.info("saving student data");
		Students students = mapper.map(studentDTO, Students.class);
		Students saved = studentRepository.save(students);
		
		
		return mapper.map(saved, StudentDTO.class);
	}

	@Override
	public Page<StudentDTO> getStudents(int page, int size) {
		log.info("list of student from {}", page);
		
		PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Direction.DESC, "id"));
		
		return studentRepository.findByActiveTrue(pageRequest).map(student -> mapper.map(student, StudentDTO.class));
	}

	@Override
	@Transactional(readOnly = true)
	public StudentDTO getStudentById(Long id) {
		Students student = studentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("No student found"));
		
		return mapper.map(student, StudentDTO.class);
	}

}

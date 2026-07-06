package com.ty.service.impl;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ty.ModelEntity.Courses;
import com.ty.controller.CourseController;
import com.ty.dto.CourseDTO;
import com.ty.repository.CourseRepository;
import com.ty.service.CourseService;



@Service
@Transactional
public class CourseServiceImpl implements CourseService {
	
	private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);
	
	private final CourseRepository courseRepository;
	private final ModelMapper mapper;
	
	CourseServiceImpl(CourseRepository courseRepository, ModelMapper mapper){
		this.courseRepository = courseRepository;
		this.mapper = mapper;
	}

	@Override
	public CourseDTO createCourse(CourseDTO courseDTO) {
		log.info("creating course with code: {}", courseDTO.getCourseCode());
		Courses courses = mapper.map(courseDTO, Courses.class);
		courseRepository.save(courses);
		return mapper.map(courses, CourseDTO.class);
	}

	@Override
	public boolean existsByCourseCode(String code) {
		log.info("checking if code exists: {}", code);
		return courseRepository.existsByCourseCodeIgnoreCase(code);
	}

	@Override
	public Page<CourseDTO> getCourses(int page, int size) {
		log.info("list of course from: {}", page);
		
		PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Direction.DESC, "id"));
		
		return courseRepository.findByActiveTrue(pageRequest)
				.map(course -> mapper.map(course, CourseDTO.class));
	}

	@Override
	@Transactional(readOnly = true)
	public CourseDTO getCourseById(Long id) {
		
		Courses course = courseRepository.findById(id)
								.orElseThrow(() -> new RuntimeException("No course found"));
		
		
		return mapper.map(course, CourseDTO.class);
	}

	@Override
	public CourseDTO updateCourse(Long id, CourseDTO courseDTO) {

	    Courses course = courseRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("No course found"));

	    mapper.map(courseDTO, course);

	    Courses updated = courseRepository.save(course);

	    return mapper.map(updated, CourseDTO.class);
	}

	@Override
	public boolean existsByCourseCodeAndIdNot(String code, Long id) {
		log.info("code from update page: {}, id: {}",code, id);
		return courseRepository.existsByCourseCodeIgnoreCaseAndIdNot(code, id);
	}

}

package com.infy.api;

import java.util.List;

import com.infy.dto.ApiResponse;
import java.time.LocalDateTime;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infy.dto.TeacherDto;
import com.infy.entity.Courses;
import com.infy.exception.InfyCollegeException;
import com.infy.service.TeacherService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/infyCollege")
@CrossOrigin("*")
public class TeacherApi {
	
	private static final Logger logger = LogManager.getLogger(TeacherApi.class);

	@Autowired
	private TeacherService teacherService;
	
	@PostMapping("/add-teachers")
	public ResponseEntity<ApiResponse> addTeacher(@Valid @RequestBody TeacherDto dto) throws InfyCollegeException
	{
		logger.info("Request received to add a teacher");
		String message=teacherService.addNewTeacher(dto);
		logger.info("Teacher added successfully");
		ApiResponse response = new ApiResponse("Teacher added successfully", true,
				String.valueOf(HttpStatus.CREATED.value()), "/infyCollege/add-teachers",
				HttpStatus.CREATED, LocalDateTime.now(), message);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		
	}
	
	@GetMapping("/all-teachers")
	public ResponseEntity<ApiResponse> getAllTheachers() throws InfyCollegeException
	{
		logger.info("Request received to get all teachers");
		List<TeacherDto> teachersDtos=teacherService.getTeachers();
		logger.info("Retrieving all teachers");
		ApiResponse response = new ApiResponse("Teachers retrieved successfully", true,
				String.valueOf(HttpStatus.OK.value()), "/infyCollege/all-teachers",
				HttpStatus.OK, LocalDateTime.now(), teachersDtos);
		return ResponseEntity.ok(response);
		
	}
	
	@PostMapping("/teacher-login")
	public ResponseEntity<ApiResponse> getTeacherLogIn(@RequestBody TeacherDto dto)
			throws InfyCollegeException {
		TeacherDto teacherDto = teacherService.getTeacherData(dto);
		teacherDto.setPassword(null); // Never return the password in the response

		ApiResponse response = new ApiResponse(
				"Teacher login successful",
				true,
				String.valueOf(HttpStatus.OK.value()),
				"/infyCollege/teacher-login",
				HttpStatus.OK,
				LocalDateTime.now(),
				teacherDto
		);

		logger.info("Teacher login successful");
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/teacher-department/{department}")
	public ResponseEntity<ApiResponse> getStudentsUsingCourse(@PathVariable Courses department) throws InfyCollegeException
	{
		List<TeacherDto> teacherDto=teacherService.getTeacherUsingDepartment(department);
		logger.info("Retrieving teachers by department");
		ApiResponse response = new ApiResponse("Teachers retrieved successfully", true,
				String.valueOf(HttpStatus.OK.value()),
				"/infyCollege/teacher-department/" + department.name(),
				HttpStatus.OK, LocalDateTime.now(), teacherDto);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/update-teacher")
	public ResponseEntity<ApiResponse> updateTeacher(@RequestBody TeacherDto dto) throws InfyCollegeException
	{
		String message=teacherService.updateTeacher(dto);
		logger.info("Teacher updated successfully");
		ApiResponse response = new ApiResponse(message, true, String.valueOf(HttpStatus.OK.value()),
				"/infyCollege/update-teacher", HttpStatus.OK, LocalDateTime.now());
		return ResponseEntity.ok(response);
	}
}

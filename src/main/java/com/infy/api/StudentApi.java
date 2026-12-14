package com.infy.api;

import java.util.List;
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

import com.infy.dto.StudentDto;
import com.infy.dto.StudentApiResponce;
import com.infy.entity.Courses;
import com.infy.exception.InfyCollegeException;
import com.infy.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/infyCollege")
@CrossOrigin("*")
public class StudentApi {
	
	private static final Logger logger = LogManager.getLogger(StudentApi.class);

	@Autowired
	private StudentService studentService;
	
	@PostMapping("/addStudent")
	public ResponseEntity<StudentApiResponce> addStudent(@Valid @RequestBody StudentDto dto) throws InfyCollegeException
	{
		logger.info("Request received to add a student");
		String message= studentService.addNewStudent(dto);
		logger.info("Student added successfully");
		StudentApiResponce response = new StudentApiResponce("Student added successfully", true,
				String.valueOf(HttpStatus.CREATED.value()), "/infyCollege/addStudent",
				HttpStatus.CREATED, LocalDateTime.now(), message);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/allStudents")
	public ResponseEntity<StudentApiResponce> getAllStudents() throws InfyCollegeException
	{
		logger.info("Request received to get all students");
		List<StudentDto> studentDtos=studentService.getStudents();
		logger.info("Students retrieved successfully");
		StudentApiResponce response = new StudentApiResponce("Students retrieved successfully", true,
				String.valueOf(HttpStatus.OK.value()), "/infyCollege/allStudents",
				HttpStatus.OK, LocalDateTime.now(), studentDtos);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/studentLogin")
	public ResponseEntity<StudentApiResponce> studentLogin(@RequestBody StudentDto dto) throws InfyCollegeException
	{
		StudentDto studentDto =studentService.studentLogin(dto);
		studentDto.setPassword(null);
		logger.info("Student login successful");
		StudentApiResponce response = new StudentApiResponce("Student login successful", true,
				String.valueOf(HttpStatus.OK.value()), "/infyCollege/studentLogin",
				HttpStatus.OK, LocalDateTime.now(), studentDto);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/studentCourse/{courses}")
	public ResponseEntity<StudentApiResponce> getStudentsUsingCourse(@PathVariable Courses courses) throws InfyCollegeException
	{
		List<StudentDto> studentDtos=studentService.studentsByCourses(courses);
		logger.info("Students retrieved by course");
		StudentApiResponce response = new StudentApiResponce("Students retrieved successfully", true,
				String.valueOf(HttpStatus.OK.value()), "/infyCollege/studentCourse/" + courses.name(),
				HttpStatus.OK, LocalDateTime.now(), studentDtos);
		return ResponseEntity.ok(response);
	}

	
	@PutMapping("/updateStd")
	public ResponseEntity<StudentApiResponce> updateStudent(@RequestBody StudentDto dto) throws InfyCollegeException
	{
		String message=studentService.updateStudent(dto);
		logger.info("Student updated successfully");
		StudentApiResponce response = new StudentApiResponce(message, true,
				String.valueOf(HttpStatus.OK.value()), "/infyCollege/updateStd",
				HttpStatus.OK, LocalDateTime.now());
		return ResponseEntity.ok(response);
		
	}
}

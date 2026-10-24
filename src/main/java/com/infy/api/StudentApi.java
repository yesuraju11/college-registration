package com.infy.api;

import java.util.List;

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
import com.infy.entity.Courses;
import com.infy.exception.InfyCollegeException;
import com.infy.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/infyCollege")
@CrossOrigin("*")
public class StudentApi {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/addStudent")
	public ResponseEntity<String> addStudent(@Valid @RequestBody  StudentDto dto) throws InfyCollegeException
	{
		String message= studentService.addNewStudent(dto);
		return new ResponseEntity<String>(message,HttpStatus.CREATED);
	}
	
	@GetMapping("/allStudents")
	public ResponseEntity<List<StudentDto>> getAllStudents() throws InfyCollegeException
	{
		List<StudentDto> studentDtos=studentService.getStudents();
		return new ResponseEntity<List<StudentDto>>(studentDtos,HttpStatus.OK);
	}
	
	@PostMapping("/studentLogin")
	public ResponseEntity<StudentDto> studentLogin(@RequestBody StudentDto dto) throws InfyCollegeException
	{
		StudentDto studentDto =studentService.studentLogin(dto);
		return new ResponseEntity<StudentDto>(studentDto,HttpStatus.OK);
	}
	
	@GetMapping("/studentCourse/{courses}")
	public ResponseEntity<List<StudentDto>> getStudentsUsingCourse(@PathVariable Courses courses) throws InfyCollegeException
	{
		List<StudentDto> studentDtos=studentService.studentsByCourses(courses);
		return new ResponseEntity<>(studentDtos,HttpStatus.OK);
	}

	
	@PutMapping("/updateStd")
	public ResponseEntity<String> updateStudent(@RequestBody StudentDto dto) throws InfyCollegeException
	{
		String messagae=studentService.updateStudent(dto);
		return new ResponseEntity<String>(messagae,HttpStatus.OK);
		
	}
}

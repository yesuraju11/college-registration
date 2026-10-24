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

import com.infy.dto.TeacherDto;
import com.infy.entity.Courses;
import com.infy.exception.InfyCollegeException;
import com.infy.service.TeacherService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/infyCollege")
@CrossOrigin("*")
public class TeacherApi {
	
	@Autowired
	private TeacherService teacherService;
	
	@PostMapping("/addTeachers")
	public ResponseEntity<String> addTeacher(@Valid @RequestBody TeacherDto dto) throws InfyCollegeException
	{
		String message=teacherService.addNewTeacher(dto);
		return new ResponseEntity<>(message,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/allTeachers")
	public ResponseEntity<List<TeacherDto>> getAllTheachers() throws InfyCollegeException
	{
		List<TeacherDto> teachersDtos=teacherService.getTeachers();
		return new ResponseEntity<List<TeacherDto>>(teachersDtos, HttpStatus.OK);
		
	}
	
	@PostMapping("/teacherLogin")
	public ResponseEntity<TeacherDto> getTeacherLogIn(@RequestBody TeacherDto dto) throws InfyCollegeException
	{
		TeacherDto teacherDto=teacherService.getTeacherData(dto);
		return new ResponseEntity<TeacherDto>(teacherDto,HttpStatus.OK);
	}
	
	@GetMapping("/teacherDepartment/{department}")
	public ResponseEntity<List<TeacherDto>> getStudentsUsingCourse(@PathVariable Courses department) throws InfyCollegeException
	{
		List<TeacherDto> teacherDto=teacherService.getTeacherUsingDepartment(department);
		return new ResponseEntity<>(teacherDto,HttpStatus.OK);
	}
	
	@PutMapping("/updateTeacher")
	public ResponseEntity<String> updateTeacher(@RequestBody TeacherDto dto) throws InfyCollegeException
	{
		String message=teacherService.updateTeacher(dto);
		return new ResponseEntity<String>(message,HttpStatus.OK);
	}
}

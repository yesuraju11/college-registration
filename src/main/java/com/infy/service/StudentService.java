package com.infy.service;

import java.util.List;

import com.infy.dto.StudentDto;
import com.infy.entity.Courses;
import com.infy.exception.InfyCollegeException;

public interface StudentService {
	
	public String addNewStudent(StudentDto studentDto)throws InfyCollegeException;
	public List<StudentDto> getStudents()throws InfyCollegeException;
	public StudentDto studentLogin(StudentDto dto) throws InfyCollegeException;
	public List<StudentDto> studentsByCourses(Courses courses) throws InfyCollegeException;
	public String updateStudent(StudentDto studentDto)throws InfyCollegeException;
}

package com.infy.service;

import java.util.List;

import com.infy.dto.TeacherDto;
import com.infy.entity.Courses;
import com.infy.exception.InfyCollegeException;

public interface TeacherService {

	public String addNewTeacher(TeacherDto teacherDto) throws InfyCollegeException;
	public List<TeacherDto> getTeachers() throws InfyCollegeException;
	public TeacherDto getTeacherData(TeacherDto dto) throws InfyCollegeException;
	public List<TeacherDto> getTeacherUsingDepartment(Courses department) throws InfyCollegeException;
	public String updateTeacher(TeacherDto teacherDto) throws InfyCollegeException;
}

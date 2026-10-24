package com.infy.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infy.dto.TeacherDto;
import com.infy.entity.Courses;
import com.infy.entity.Teachers;
import com.infy.exception.InfyCollegeException;
import com.infy.repository.TeacherRepo;

@Service
public class TeacherServiceImpl implements TeacherService{
	
	@Autowired
	private TeacherRepo teacherRepo;
	
	private ModelMapper mapper=new ModelMapper();
	

	@Override
	public String addNewTeacher(TeacherDto teacherDto)throws InfyCollegeException {
	Teachers emailExist=teacherRepo.findByEmailId(teacherDto.getEmailId());
	  if(emailExist==null)
	  {
		Teachers teachers=mapper.map(teacherDto, Teachers.class);
		Teachers teachers2=teacherRepo.save(teachers);
		return "Theacher Add "+teachers2.getTeacherId();
	  }
	  else
	  {
		  throw new InfyCollegeException("SERVICE.TEACHER.EXIST");
	  }
	}


	@Override
	public List<TeacherDto> getTeachers() throws InfyCollegeException{
		List<Teachers> teachers=teacherRepo.findAll();
		List<TeacherDto> teacherDtos=new ArrayList<TeacherDto>();
		for(Teachers t:teachers)
		{
			TeacherDto dto=mapper.map(t, TeacherDto.class);
			teacherDtos.add(dto);
		}
		return teacherDtos;
	}


	@Override
	public TeacherDto getTeacherData(TeacherDto dto) throws InfyCollegeException{
		Teachers teachers=teacherRepo.findByEmailId(dto.getEmailId());
		if(teachers!=null)
		{
			if(teachers.getPassword().equals(dto.getPassword()))
			{
				return mapper.map(teachers, TeacherDto.class);
			}
			throw new InfyCollegeException("SERVICE.TEACHER.INVALID_PASSWORD");
		}
		
		throw new InfyCollegeException("SERVICE.TEACHER.INVALID_EMAIL");
	}


	@Override
	public List<TeacherDto> getTeacherUsingDepartment(Courses department) throws InfyCollegeException {
		List<Teachers> teachers=teacherRepo.findBydepartment(department);
		if(teachers!=null && !teachers.isEmpty())
		{
			List<TeacherDto> teacherDtos=new ArrayList<TeacherDto>();
			for(Teachers t: teachers)
			{
			    teacherDtos.add(mapper.map(t, TeacherDto.class));	
			}
			return teacherDtos;
		}
		else
		{
		    throw new InfyCollegeException("SERVICE.TEACHER.DEPARTMENT");
		}
		
	}


	@Override
	public String updateTeacher(TeacherDto teacherDto) throws InfyCollegeException {
		
		Optional<Teachers> optional=teacherRepo.findById(teacherDto.getTeacherId());
		if(!optional.isEmpty())
		{
			Teachers teachers=teacherRepo.save(mapper.map(teacherDto, Teachers.class));
			 return "Updated Succesfully";
			
		}
		
		throw new InfyCollegeException("SERVICE.TEACHER.NOTEXIST");
	}

}

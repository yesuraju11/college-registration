package com.infy.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infy.dto.StudentDto;
import com.infy.entity.Courses;
import com.infy.entity.Students;
import com.infy.exception.InfyCollegeException;
import com.infy.repository.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentRepo studentRepo;
	
	private ModelMapper mapper=new ModelMapper();
	
	@Override
	public String addNewStudent(StudentDto studentDto) throws InfyCollegeException{
		Students emailExist=studentRepo.findByEmailId(studentDto.getEmailId());
		if(emailExist==null)
		{
		Students students=studentRepo.save(mapper.map(studentDto, Students.class));
		return "student added "+ students.getStudentId();
		}
		else
		{
			throw new InfyCollegeException("SERVICE.STUDENT.EXIST");
		}
		
		
	}

	@Override
	public List<StudentDto> getStudents() throws InfyCollegeException{
		List<Students> students=studentRepo.findAll();
		List<StudentDto> studentDtos=new ArrayList<StudentDto>();
		for(Students s:students)
		{
			StudentDto dto=mapper.map(s, StudentDto.class);
			studentDtos.add(dto);
		}
		return studentDtos;
	}

	@Override
	public StudentDto studentLogin(StudentDto dto) throws InfyCollegeException {
		Students students=studentRepo.findByEmailId(dto.getEmailId());
		if(students!=null)
		{
			if(dto.getPassword().equals(students.getPassword()))
			{
				return mapper.map(students, StudentDto.class);
			}
			throw new InfyCollegeException("SERVICE.STUDENT.INVALID_PASSWORD");
		}
		throw new InfyCollegeException("SERVICE.STUDENT.INVALID_EMAIL");
	}

	@Override
	public List<StudentDto> studentsByCourses(Courses courses) throws InfyCollegeException {
		List<Students> students=studentRepo.findByCourses(courses);
		if(students!=null)
		{
			List<StudentDto>studentDtos=new ArrayList<StudentDto>();
			for(Students s: students)
			{
				StudentDto dtoStd=mapper.map(s, StudentDto.class);
				studentDtos.add(dtoStd);
			}
			return studentDtos;
		}
		throw new InfyCollegeException("SERVICE.STUDENT.INVALID_COURSE");
	}

	@Override
	public String updateStudent(StudentDto studentDto) throws InfyCollegeException {
     Optional<Students> students=studentRepo.findById(studentDto.getStudentId());
     
     if(!students.isEmpty())
     {
    	 Students student=mapper.map(studentDto, Students.class);

    	 studentRepo.save(student);
    	 return "Updates Succesfully";
     }
     
//     Students student=students.orElseThrow(()-> new InfyCollegeException("SERVICE.STUDENT.EXIST"));
     throw new InfyCollegeException("SERVICE.STUDENT.EXIST");
	  
	}

}

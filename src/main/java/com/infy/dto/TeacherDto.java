package com.infy.dto;

import java.time.LocalDate;

import com.infy.entity.Courses;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
@Data
public class TeacherDto {

	
	private int teacherId;
	
	@NotNull(message = "{teacher.name.notnull}")
	@Pattern(regexp = "[A-Z][a-z]+([ ][A-Z][a-z]*)*", message = "{teacher.name.invalid}")
	private String    fname;
	
	@NotNull(message = "{teacher.email.notnull}")
	@Email(message = "{teacher.email.invalid}")
	private String   emailId;
	
	@NotNull(message = "{teacher.contact.notnull}")
	@Pattern(regexp = "[0-9]{10}", message = "{teacher.contact.invalid}")
	private String  contact;
	
	@NotNull(message = "{teacher.password.notnull}")
	@Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[@#$!%?&])(?=.*[\\d])[A-Za-z0-9@#$!%?&]{8,}$",message = "{teacher.password.invalid}")
	private String  password;
	
	@NotNull(message = "{teacher.subject.notnull}")
	private String   subject;
	
	@NotNull(message = "{teacher.department.notnull}")
	private Courses  department;
	
	@NotNull(message = "{teacher.designation.notnull}")
	private String   designation;
	
	@NotNull(message = "{teacher.gender.notnull}")
	private String   gender;
	
	@NotNull(message = "{teacher.experience.notnull}")
	private String  experience;
	
	@NotNull(message = "{teacher.joiningDate.notnull}")
	@FutureOrPresent(message = "{teacher.joiningDate.invalid}")
	private LocalDate   joiningDate;
	
	private String address;

}

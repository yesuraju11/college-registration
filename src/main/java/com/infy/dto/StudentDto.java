package com.infy.dto;

import java.time.LocalDate;

import com.infy.entity.Courses;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class StudentDto {

	private int studentId;
	
	@NotNull(message = "{student.name.notnull}")
	@Pattern(regexp = "[A-Z][a-z]+([ ][A-Z][a-z]*)*", message = "{student.name.invalid}")
	private String   fname;
	
	@NotNull(message = "{student.email.notnull}")
	@Email(message = "{student.email.invalid}")
	private String    emailId;
	
	@NotNull(message = "{student.contact.notnull}")
	@Pattern(regexp = "[0-9]{10}", message = "{student.contact.invalid}")
	private String    contact;
	
	@NotNull(message = "{student.password.notnull}")
	@Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[@#$!%?&])(?=.*[\\d])[A-Za-z0-9@#$!%?&]{8,}$",message = "{student.password.invalid}")
	private String   password;
	
	@NotNull(message = "{student.course.notnull}")
	private Courses    courses;
	
	@NotNull(message = "{student.gender.notnull}")
	private String    gender;
	
	@NotNull(message = "{student.dob.notnull}")
	@Past(message = "{student.dob.invalid}")
	private LocalDate   dob;
	
	@NotNull(message = "{student.joiningDate.notnull}")
	@FutureOrPresent(message = "{student.joiningDate.invalid}")
	private LocalDate   joiningDate;
	
	@NotNull(message = "{student.year.notnull}")
	private String    year;
	
	@NotNull(message = "{student.fee.notnull}")
	private String    fee;
	
	private String address;
}

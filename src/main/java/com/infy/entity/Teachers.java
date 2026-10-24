package com.infy.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Teachers {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int teacherId;
	private String    fname;
	private String   emailId;
	private String  contact;
	private String  password;
	private String   subject;
	@Enumerated(EnumType.STRING)
	private Courses  department;
	private String   designation;
	private String   gender;
	private String  experience;
	private LocalDate   joiningDate;
	private String address;
}

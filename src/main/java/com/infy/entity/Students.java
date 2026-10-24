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
public class Students {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int studentId;
	private String   fname;
	private String    emailId;
	private String    contact;
	private String   password;
	@Enumerated(EnumType.STRING)
	private Courses    courses;
	private String    gender;
	private LocalDate   dob;
	private LocalDate   joiningDate;
	private String    year;
	private String    fee;
	private String address;
}

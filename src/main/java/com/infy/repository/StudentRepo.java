package com.infy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infy.entity.Courses;
import com.infy.entity.Students;
@Repository
public interface StudentRepo extends JpaRepository<Students, Integer>{

	public Students findByEmailId(String emailId);
	public List<Students> findByCourses(Courses courses);
}

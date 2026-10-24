package com.infy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infy.entity.Courses;
import com.infy.entity.Teachers;
@Repository
public interface TeacherRepo extends JpaRepository<Teachers, Integer> {
public Teachers findByEmailId(String emailId);
public List<Teachers> findBydepartment(Courses department);
}

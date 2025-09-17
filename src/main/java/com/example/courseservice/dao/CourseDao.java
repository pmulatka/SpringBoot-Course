package com.example.courseservice.dao;

import com.example.courseservice.entity.Course;
import org.springframework.data.repository.CrudRepository;

public interface CourseDao extends CrudRepository<Course,Integer> {
}

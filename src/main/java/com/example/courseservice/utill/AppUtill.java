package com.example.courseservice.utill;

import com.example.courseservice.dto.CourseRequestDTO;
import com.example.courseservice.dto.CourseResponseDTO;
import com.example.courseservice.entity.Course;

public class AppUtill {

    public static Course mapDTOToEntity(CourseRequestDTO courseRequestDTO){
        Course course=new Course();
        course.setCourseName(courseRequestDTO.getCourseName());
        course.setCourseId(courseRequestDTO.getCourseId());
        return course;

    }

    public static CourseResponseDTO mapEntityToDTO(Course course){

        CourseResponseDTO courseResponseDTO = new CourseResponseDTO();
        courseResponseDTO.setCourseId(course.getCourseId());
        courseResponseDTO.setCourseName(course.getCourseName());

        return courseResponseDTO;

    }

}

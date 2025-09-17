package com.example.courseservice.service;

import com.example.courseservice.dao.CourseDao;
import com.example.courseservice.dto.CourseRequestDTO;
import com.example.courseservice.dto.CourseResponseDTO;
import com.example.courseservice.entity.Course;
import com.example.courseservice.utill.AppUtill;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class CourseService {

    private CourseDao courseDao;

    public CourseService(CourseDao courseDao){
        this.courseDao=courseDao;
    }
  //  public List<Course> courseDatabase=new ArrayList();

    public CourseResponseDTO onBoardNewCourse(CourseRequestDTO courseRequestDto){
        Course course= AppUtill.mapDTOToEntity(courseRequestDto);

        CourseResponseDTO courseResponseDTO =AppUtill.mapEntityToDTO(courseDao.save(course));//convert entity to response DTO
        //courseDatabase.add(course);
        return courseResponseDTO;
    }

    public List<CourseResponseDTO> viewAllCourses(){
      // return courseDatabase;
        return StreamSupport.stream(courseDao.findAll().spliterator(),false)
                .map(course->AppUtill.mapEntityToDTO(course))
                .collect(Collectors.toList());
    }

    public int delete(int courseId){
              //  courseDatabase.removeIf(course->course.getCourseId()==courseId);
        return courseId;

    }

}
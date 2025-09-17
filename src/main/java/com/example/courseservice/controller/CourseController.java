package com.example.courseservice.controller;

import com.example.courseservice.dto.CourseRequestDTO;
import com.example.courseservice.entity.Course;
import com.example.courseservice.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("course")
public class CourseController {

    CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService=courseService;
    }

    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody CourseRequestDTO courseRequestDTO) {
        courseService.onBoardNewCourse(courseRequestDTO);
        return new ResponseEntity<>("Created", HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> viewAllCourses(){
        return new ResponseEntity<>(courseService.viewAllCourses(),HttpStatus.OK);
    }

    @DeleteMapping("/{courseID}")
    public ResponseEntity<?> deleteCourse(@PathVariable("courseID") int courseId){

        return new ResponseEntity<>(courseService.delete(courseId),HttpStatus.NO_CONTENT);
    }


}


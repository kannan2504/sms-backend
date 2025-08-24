package com.example.StudentMS2.controller;

import com.example.StudentMS2.DTO.CourseRequestDTO;
import com.example.StudentMS2.DTO.courseDTO;
import com.example.StudentMS2.entity.Courses;
import com.example.StudentMS2.service.coursesservice;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/courses")

public class coursescontroller {

    @Autowired
    private coursesservice coursesservice;

    @GetMapping
    public List<courseDTO> findAllCourses() {
        return coursesservice.getAllCourses();
    }

    @GetMapping("/{id}")
    public courseDTO getCourses(@PathVariable Long id) {
        return coursesservice.getCourses(id);
    }

    @PostMapping("/add/{teacherId}")
    public courseDTO createCourse(@RequestBody Courses courses,@PathVariable Long teacherId) {
        return coursesservice.addCourse(courses,teacherId);
    }

}

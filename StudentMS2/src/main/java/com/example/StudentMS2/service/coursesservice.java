package com.example.StudentMS2.service;


import com.example.StudentMS2.DTO.CourseRequestDTO;
import com.example.StudentMS2.DTO.courseDTO;
import com.example.StudentMS2.entity.Courses;
import com.example.StudentMS2.entity.Teacher;
import com.example.StudentMS2.repository.coursesrepository;
import com.example.StudentMS2.repository.studentrepository;
import com.example.StudentMS2.repository.teacherrepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class coursesservice {


    private final coursesrepository coursesrepository;

    @Autowired
    private teacherrepository teacherrepository;

    @Autowired
    private studentrepository studentrepository;


    private courseDTO mapToDTO(Courses course) {
        courseDTO dto = new courseDTO();
        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setDuration(course.getDuration());
        dto.setTeacherName(course.getTeacher() != null ? course.getTeacher().getName() : null);


        return dto;
    }

    public List<courseDTO> getAllCourses() {
        return coursesrepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }


    public courseDTO getCourses(Long id) {
        Courses course = coursesrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id " + id));
        return mapToDTO(course);
    }

    public courseDTO addCourse(Courses courses, Long teacherId) {
        Teacher teacher = teacherrepository.findById(teacherId).orElseThrow();
        courses.setTeacher(teacher);
        Courses saved = coursesrepository.save(courses);
        return mapToDTO(saved);
    }
}
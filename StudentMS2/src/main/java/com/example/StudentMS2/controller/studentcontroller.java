package com.example.StudentMS2.controller;

import com.example.StudentMS2.DTO.studentDTO;
import com.example.StudentMS2.entity.Student;
import com.example.StudentMS2.service.studentservice;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor

public class studentcontroller {

   private final studentservice studentservice;

    @GetMapping
        public List<studentDTO> getAllStudents(){
            return studentservice.getAllStudents();

    }

    @GetMapping("/{id}")
    public studentDTO getStudent(@PathVariable Long id){
        return studentservice.getStudentById(id);
    }

    @PostMapping
    public studentDTO addStudent(@RequestBody Student student){

        return studentservice.addStudent(student);
    }


    @PostMapping("/{studentId}/enroll/{courseId}")
    public String enrollStudent(@PathVariable Long studentId,@PathVariable Long courseId){
        studentservice.enrollStudent(studentId,courseId);
        return "Student enrolled successfully";
    }
    @PutMapping("/{id}")

        public studentDTO updateStudent(@PathVariable Long id, @RequestBody Student student){
        return studentservice.updateStudent(id,student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        studentservice.deleteStudent(id);
    }
}


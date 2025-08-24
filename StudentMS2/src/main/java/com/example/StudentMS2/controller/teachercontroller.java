package com.example.StudentMS2.controller;

import com.example.StudentMS2.DTO.teacherDTO;
import com.example.StudentMS2.entity.Teacher;
import com.example.StudentMS2.service.teacherservice;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/teachers")

public class teachercontroller {
@Autowired
teacherservice teacherservice;

    @GetMapping
        public List<teacherDTO> getAllTeacher()
    {
        return teacherservice.getAllTeacher();
    }
    @GetMapping("/{id}")
        public teacherDTO getTeacher(@PathVariable Long id){
        return teacherservice.getById(id);
    }

    @PostMapping
        public teacherDTO createTeacher(@RequestBody Teacher teacher){
        return teacherservice.saveTeacher(teacher);
    }


}

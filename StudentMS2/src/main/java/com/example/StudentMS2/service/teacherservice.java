package com.example.StudentMS2.service;

import com.example.StudentMS2.DTO.teacherDTO;
import com.example.StudentMS2.entity.Teacher;
import com.example.StudentMS2.repository.teacherrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class teacherservice {


    @Autowired
    teacherrepository teacherrepository;

    private teacherDTO mapToDTO(Teacher teacher) {
        teacherDTO dto = new teacherDTO();
        dto.setId(teacher.getId());
        dto.setName(teacher.getName());
        dto.setSubject(teacher.getSubject());
        dto.setExperience(teacher.getExperience());
        dto.setCourse(teacher.getCourses().stream().map(c -> c.getCourseName()).collect(Collectors.toList()));
        return dto;
    }

    public List<teacherDTO> getAllTeacher(){
        return teacherrepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public teacherDTO getById(Long id){
        Teacher teacher = teacherrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found "));
        return mapToDTO(teacher);
    }


    public teacherDTO saveTeacher(Teacher teacher){
        Teacher saved = teacherrepository.save(teacher);
        return mapToDTO(saved);
    }



}

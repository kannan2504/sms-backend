package com.example.StudentMS2.service;

import com.example.StudentMS2.DTO.studentDTO;
import com.example.StudentMS2.entity.Courses;
import com.example.StudentMS2.entity.Student;
import com.example.StudentMS2.repository.coursesrepository;
import com.example.StudentMS2.repository.studentrepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class studentservice {
    @Autowired
    studentrepository studentrepository;
    @Autowired
    coursesrepository coursesrepository;

    private studentDTO mapToDTO(Student student) {
        studentDTO dto = new studentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        dto.setCourses(student.getCourses().stream().map(Courses::getCourseName).toList());
        return dto;

    }


    public List<studentDTO> getAllStudents(){
        return studentrepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    public studentDTO getStudentById(Long id) {
        Student student = studentrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id "));
        return mapToDTO(student);

    }

    public studentDTO addStudent(Student student){
        Student saved = studentrepository.save(student);
        return mapToDTO(saved);
    }

    public studentDTO updateStudent(Long id,Student student){
       Student existing=studentrepository.findById(id).orElseThrow(()->new RuntimeException("Student not found"));
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setAge(student.getAge());

        Student updated= studentrepository.save(existing);
        return mapToDTO(updated);
    }


    public void deleteStudent(Long id){

        studentrepository.deleteById(id);
    }



    public void enrollStudent(Long studentId, Long courseId) {
        Student student = studentrepository.findById(studentId).orElseThrow();
        Courses course = coursesrepository.findById(courseId).orElseThrow();
        student.getCourses().add(course);
        course.getStudents().add(student);
        studentrepository.save(student);
    }
}

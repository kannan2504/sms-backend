package com.example.StudentMS2.repository;

import com.example.StudentMS2.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentrepository extends JpaRepository<Student,Long> {
}

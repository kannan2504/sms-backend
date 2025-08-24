package com.example.StudentMS2.repository;

import com.example.StudentMS2.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface teacherrepository extends JpaRepository <Teacher, Long> {
}

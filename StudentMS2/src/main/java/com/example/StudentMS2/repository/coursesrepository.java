package com.example.StudentMS2.repository;

import com.example.StudentMS2.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface coursesrepository extends JpaRepository<Courses,Long> {
}

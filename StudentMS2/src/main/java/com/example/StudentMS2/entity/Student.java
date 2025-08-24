package com.example.StudentMS2.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity
@Builder
public class Student {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String email;
    private int age;
    @ManyToMany(mappedBy = "students", cascade = CascadeType.ALL)
    private Set<Courses> courses = new HashSet<>();

}

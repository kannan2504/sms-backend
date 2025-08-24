package com.example.StudentMS2.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
@Entity
@Builder
public class Teacher {

        @Id
        @GeneratedValue
        private Long id;

        private String name;
        private int experience;
        private String subject;
        @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL)
        private List<Courses> courses=new ArrayList<>();
}

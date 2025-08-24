package com.example.StudentMS2.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data

    @AllArgsConstructor
    @NoArgsConstructor
    public class studentDTO {
        private Long id;
        private String name;
        private String email;
        private int age;
        private List<String> courses;
    }



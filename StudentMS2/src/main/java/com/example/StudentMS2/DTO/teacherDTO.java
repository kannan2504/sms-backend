package com.example.StudentMS2.DTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class teacherDTO {
    private Long id;
    private String name;
    private String subject;
    private int experience;
    private List<String> course;
}


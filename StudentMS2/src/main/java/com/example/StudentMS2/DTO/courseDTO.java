package com.example.StudentMS2.DTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class courseDTO {

        private Long id;
        private String courseName;
        private String duration;
        private String teacherName;


}



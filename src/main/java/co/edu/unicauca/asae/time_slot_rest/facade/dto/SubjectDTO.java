package co.edu.unicauca.asae.time_slot_rest.facade.dto;

import lombok.Data;

import java.util.ArrayList;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.CourseEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectDTO {
    private Long id;
    private String name;
    private int credits;
    private String academicProgram;
    private ArrayList<CourseEntity> courseList;
}
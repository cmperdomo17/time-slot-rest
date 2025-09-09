package co.edu.unicauca.asae.time_slot_rest.dataaccess.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectEntity {
    
    private Long id;
    private String name;
    private int credits;
    private String academicProgram;
    private ArrayList<CourseEntity> courseList;
}

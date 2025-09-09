package co.edu.unicauca.asae.time_slot_rest.dataaccess.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseEntity {
    
    private Long id;
    private String code;
    private SubjectEntity subject;
    private int semester;
    private String group;
    private ArrayList<TimeSlotEntity> schedules;
}

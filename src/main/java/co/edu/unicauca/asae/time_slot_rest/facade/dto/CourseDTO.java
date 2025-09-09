package co.edu.unicauca.asae.time_slot_rest.facade.dto;

import lombok.Data;

import java.util.ArrayList;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.SubjectEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTO {
    private Long id;
    private String code;
    private SubjectEntity subject;
    private int semester;
    private String group;
    private ArrayList<TimeSlotEntity> schedules;
}
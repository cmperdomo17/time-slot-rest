package co.edu.unicauca.asae.time_slot_rest.facade.dto;

import lombok.Data;

import java.util.ArrayList;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDTO {
    private Long id;
    private String name;
    private String lastName;
    private String email;
    private ArrayList<TimeSlotEntity> schedules;
}
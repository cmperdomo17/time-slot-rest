package co.edu.unicauca.asae.time_slot_rest.facade.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhysicalSpaceDTO {
    private Long id;
    private String name;
    private String type;
    private int capacity;
    private boolean active;
}
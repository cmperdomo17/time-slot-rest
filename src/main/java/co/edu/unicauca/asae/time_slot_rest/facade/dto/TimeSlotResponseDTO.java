package co.edu.unicauca.asae.time_slot_rest.facade.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimeSlotResponseDTO {
    
    private String responseCode;
    private String message;
    private TimeSlotDTO timeSlot;

    public static TimeSlotResponseDTO success(String message, TimeSlotDTO timeSlot) {
        return new TimeSlotResponseDTO("SUCCESS", message, timeSlot);
    }

    public static TimeSlotResponseDTO error(String message) {
        return new TimeSlotResponseDTO("ERROR", message, null);
    }
}
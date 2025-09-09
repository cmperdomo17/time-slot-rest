package co.edu.unicauca.asae.time_slot_rest.facade.chain;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;
import co.edu.unicauca.asae.time_slot_rest.exception.BusinessRuleException;

import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

@Component
public class TimeRangeValidator extends AbstractTimeSlotValidator {
    
    private static final LocalTime START_LIMIT = LocalTime.of(6, 0);
    private static final LocalTime END_LIMIT = LocalTime.of(22, 0);
    private static final List<String> ALLOWED_DAYS = Arrays.asList(
            "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY"
    );
    
    @Override
    protected void doValidate(TimeSlotEntity timeSlot, Long excludeId) {

        if (timeSlot.getStartTime() == null || timeSlot.getEndTime() == null) {
            throw new BusinessRuleException("Start time and end time are required");
        }
        
        if (timeSlot.getStartTime().isBefore(START_LIMIT) || timeSlot.getEndTime().isAfter(END_LIMIT)) {
            throw new BusinessRuleException("TimeSlot must be between 06:00 and 22:00");
        }
        
        if (timeSlot.getStartTime().isAfter(timeSlot.getEndTime()) ||
            timeSlot.getStartTime().equals(timeSlot.getEndTime())) {
            throw new BusinessRuleException("Start time must be before end time");
        }
        
        // Validar día de la semana
        if (timeSlot.getDay() == null || !ALLOWED_DAYS.contains(timeSlot.getDay().toUpperCase())) {
            throw new BusinessRuleException("TimeSlot must be scheduled from Monday to Saturday");
        }
    }
}
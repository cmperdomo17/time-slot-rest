package co.edu.unicauca.asae.time_slot_rest.facade.chain;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;

public interface TimeSlotValidator {
    void setNext(TimeSlotValidator nextValidator);
    void validate(TimeSlotEntity timeSlot, Long excludeId);
}
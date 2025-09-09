package co.edu.unicauca.asae.time_slot_rest.facade.chain;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;

public abstract class AbstractTimeSlotValidator implements TimeSlotValidator {
    
    private TimeSlotValidator nextValidator;
    
    @Override
    public void setNext(TimeSlotValidator nextValidator) {
        this.nextValidator = nextValidator;
    }
    
    @Override
    public void validate(TimeSlotEntity timeSlot, Long excludeId) {
        doValidate(timeSlot, excludeId);
        if (nextValidator != null) {
            nextValidator.validate(timeSlot, excludeId);
        }
    }
    
    protected abstract void doValidate(TimeSlotEntity timeSlot, Long excludeId);
}
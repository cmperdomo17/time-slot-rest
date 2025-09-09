package co.edu.unicauca.asae.time_slot_rest.facade.chain;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.PhysicalSpaceEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.PhysicalSpaceRepository;
import co.edu.unicauca.asae.time_slot_rest.exception.BusinessRuleException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class PhysicalSpaceActiveValidator extends AbstractTimeSlotValidator {
    
    private final PhysicalSpaceRepository physicalSpaceRepository;
    
    @Override
    protected void doValidate(TimeSlotEntity timeSlot, Long existingId) {
        log.debug("Validating physical space is active for space ID: {}", timeSlot.getPhysicalSpace());
        
        Long physicalSpaceId = timeSlot.getPhysicalSpace() != null ? 
            timeSlot.getPhysicalSpace().getId() : null;
            
        if (physicalSpaceId == null) {
            throw new BusinessRuleException("Physical space ID is required");
        }
        
        Optional<PhysicalSpaceEntity> physicalSpace = physicalSpaceRepository.findById(physicalSpaceId);
        
        if (physicalSpace.isEmpty()) {
            throw new BusinessRuleException("Physical space not found with ID: " + physicalSpaceId);
        }
        
        if (!physicalSpace.get().isActive()) {
            throw new BusinessRuleException("Cannot assign TimeSlot to inactive physical space: " + 
                physicalSpace.get().getName());
        }
        
        log.debug("Physical space validation passed for space: {}", physicalSpace.get().getName());
    }
}
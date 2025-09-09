package co.edu.unicauca.asae.time_slot_rest.facade.chain;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.PhysicalSpaceEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.PhysicalSpaceRepository;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.TimeSlotRepository;
import co.edu.unicauca.asae.time_slot_rest.exception.BusinessRuleException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class PhysicalSpaceConflictValidator extends AbstractTimeSlotValidator {
    
    private final TimeSlotRepository timeSlotRepository;
    private final PhysicalSpaceRepository physicalSpaceRepository;
    
    @Override
    protected void doValidate(TimeSlotEntity timeSlot, Long existingId) {
        if (timeSlot.getPhysicalSpace() == null) {
            return; // Already validated in PhysicalSpaceActiveValidator
        }
        
        log.debug("Validating physical space conflict for space ID: {}", timeSlot.getPhysicalSpace().getId());
        
        Long physicalSpaceId = timeSlot.getPhysicalSpace().getId();
        String day = timeSlot.getDay();
        LocalTime startTime = timeSlot.getStartTime();
        LocalTime endTime = timeSlot.getEndTime();
        
        // Get physical space name from repository
        Optional<PhysicalSpaceEntity> physicalSpaceOpt = physicalSpaceRepository.findById(physicalSpaceId);
        String spaceName = physicalSpaceOpt.map(PhysicalSpaceEntity::getName).orElse("Unknown Space");
        
        // Find conflicts excluding the timeSlot being updated
        List<TimeSlotEntity> conflictingSlots = timeSlotRepository.findAll().stream()
                .filter(existing -> !existing.getId().equals(existingId)) // Exclude the one being updated
                .filter(existing -> existing.getPhysicalSpace() != null)
                .filter(existing -> existing.getPhysicalSpace().getId().equals(physicalSpaceId))
                .filter(existing -> existing.getDay().equals(day))
                .filter(existing -> timeSlotsOverlap(
                        existing.getStartTime(), existing.getEndTime(),
                        startTime, endTime
                ))
                .collect(Collectors.toList());
        
        if (!conflictingSlots.isEmpty()) {
            throw new BusinessRuleException(String.format(
                    "Physical space '%s' is already occupied on %s from %s to %s",
                    spaceName, day, startTime, endTime
            ));
        }
        
        log.debug("Physical space conflict validation passed");
    }
    
    private boolean timeSlotsOverlap(LocalTime start1, LocalTime end1, LocalTime start2, LocalTime end2) {
        return start1.isBefore(end2) && start2.isBefore(end1);
    }
}
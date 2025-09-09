package co.edu.unicauca.asae.time_slot_rest.facade.chain;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TeacherEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.TimeSlotRepository;
import co.edu.unicauca.asae.time_slot_rest.exception.BusinessRuleException;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class TeacherConflictValidator extends AbstractTimeSlotValidator {
    
    private final TimeSlotRepository timeSlotRepository;
    private final TeacherRepository teacherRepository;
    
    @Override
    protected void doValidate(TimeSlotEntity timeSlot, Long existingId) {
        log.debug("Validating teacher conflict for teachers: {}", timeSlot.getTeachers());
        
        if (timeSlot.getTeachers() == null || timeSlot.getTeachers().isEmpty()) {
            throw new BusinessRuleException("At least one teacher must be assigned to the time slot");
        }
        
        String day = timeSlot.getDay();
        LocalTime startTime = timeSlot.getStartTime();
        LocalTime endTime = timeSlot.getEndTime();
        
        for (TeacherEntity teacher : timeSlot.getTeachers()) {

            Optional<TeacherEntity> teacherOpt = teacherRepository.findById(teacher.getId());
            String teacherName = teacherOpt.map(TeacherEntity::getName).orElse("Unknown Teacher");
            
            List<TimeSlotEntity> conflictingSlots = timeSlotRepository.findAll().stream()
                    .filter(existing -> !existing.getId().equals(existingId)) // Excluir el que se está actualizando
                    .filter(existing -> existing.getTeachers() != null)
                    .filter(existing -> existing.getTeachers().stream()
                            .anyMatch(t -> t.getId().equals(teacher.getId())))
                    .filter(existing -> existing.getDay().equals(day))
                    .filter(existing -> timeSlotsOverlap(
                            existing.getStartTime(), existing.getEndTime(),
                            startTime, endTime
                    ))
                    .collect(Collectors.toList());
            
            if (!conflictingSlots.isEmpty()) {
                throw new BusinessRuleException(String.format(
                        "Teacher '%s' already has a class assigned on %s from %s to %s",
                        teacherName, day, startTime, endTime
                ));
            }
        }
        
        log.debug("Teacher conflict validation passed");
    }
    
    private boolean timeSlotsOverlap(LocalTime start1, LocalTime end1, LocalTime start2, LocalTime end2) {
        return start1.isBefore(end2) && start2.isBefore(end1);
    }
}

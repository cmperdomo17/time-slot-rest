package co.edu.unicauca.asae.time_slot_rest.facade.chain;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class TimeSlotValidationConfig {

    @Bean
    public TimeSlotValidator timeSlotValidationChain(
            TimeRangeValidator timeRangeValidator,
            PhysicalSpaceActiveValidator physicalSpaceActiveValidator,
            PhysicalSpaceConflictValidator physicalSpaceConflictValidator,
            TeacherConflictValidator teacherConflictValidator) {

        timeRangeValidator.setNext(physicalSpaceActiveValidator);
        physicalSpaceActiveValidator.setNext(physicalSpaceConflictValidator);
        physicalSpaceConflictValidator.setNext(teacherConflictValidator);

        return timeRangeValidator;
    }
}
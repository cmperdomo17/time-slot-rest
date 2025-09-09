package co.edu.unicauca.asae.time_slot_rest.facade.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import javax.validation.constraints.*;
import java.time.LocalTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimeSlotDTO {

    private Long id;

    @NotBlank(message = "Day cannot be blank")
    @Pattern(regexp = "^(MONDAY|TUESDAY|WEDNESDAY|THURSDAY|FRIDAY|SATURDAY)$", message = "Day must be a valid weekday (MONDAY to SATURDAY)")
    private String day;

    @NotNull(message = "Start time cannot be null")
    private LocalTime startTime;

    @NotNull(message = "End time cannot be null")
    private LocalTime endTime;

    @NotNull(message = "Course ID cannot be null")
    @Positive(message = "Course ID must be positive")
    private Long courseId;

    @NotNull(message = "Physical space ID cannot be null")
    @Positive(message = "Physical space ID must be positive")
    private Long physicalSpaceId;

    @NotEmpty(message = "Teacher IDs list cannot be empty")
    @Size(min = 1, max = 5, message = "Must have between 1 and 5 teachers")
    private List<@Positive(message = "Teacher ID must be positive") Long> teacherIds;
}
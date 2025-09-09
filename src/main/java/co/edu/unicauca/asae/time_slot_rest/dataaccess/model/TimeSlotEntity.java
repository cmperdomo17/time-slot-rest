package co.edu.unicauca.asae.time_slot_rest.dataaccess.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimeSlotEntity {

    public static final String MONDAY = "MONDAY";
    public static final String TUESDAY = "TUESDAY";
    public static final String WEDNESDAY = "WEDNESDAY";
    public static final String THURSDAY = "THURSDAY";
    public static final String FRIDAY = "FRIDAY";
    public static final String SATURDAY = "SATURDAY";
    
    public static final List<String> VALID_DAYS = Arrays.asList(
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
    );
    
    private Long id;
    private String day;
    private LocalTime startTime;
    private LocalTime endTime;
    private CourseEntity course;
    private PhysicalSpaceEntity physicalSpace;
    private List<TeacherEntity> teachers;
    
    public static boolean isValidDay(String day) {
        return day != null && VALID_DAYS.contains(day.toUpperCase());
    }
    
    public String getDayDisplayName() {
        switch (day.toUpperCase()) {
            case MONDAY: return "Monday";
            case TUESDAY: return "Tuesday";
            case WEDNESDAY: return "Wednesday";
            case THURSDAY: return "Thursday";
            case FRIDAY: return "Friday";
            case SATURDAY: return "Saturday";
            default: return day;
        }
    }
}

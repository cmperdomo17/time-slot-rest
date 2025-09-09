package co.edu.unicauca.asae.time_slot_rest.dataaccess.repository;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;
import org.springframework.stereotype.Repository;

// import java.time.LocalTime;
import java.util.*;

@Repository("timeSlotRepository")
public class TimeSlotRepository {

    private final Map<Long, TimeSlotEntity> timeSlotMap;

    public TimeSlotRepository() {
        this.timeSlotMap = new HashMap<>();
        // loadTimeSlots();
    }

    // private void loadTimeSlots() {
    //     timeSlotMap.put(1L, new TimeSlotEntity(1L, TimeSlotEntity.MONDAY, LocalTime.of(8, 0), LocalTime.of(10, 0), null, null, null));
    //     timeSlotMap.put(2L, new TimeSlotEntity(2L, TimeSlotEntity.TUESDAY, LocalTime.of(10, 0), LocalTime.of(12, 0), null, null, null));
    // }

    public TimeSlotEntity save(TimeSlotEntity timeSlot) {
        this.timeSlotMap.put(timeSlot.getId(), timeSlot);
        return timeSlot;
    }

    public Optional<TimeSlotEntity> update(Long id, TimeSlotEntity timeSlot) {
        System.out.println("Invoking update TimeSlot");
        if (this.timeSlotMap.containsKey(id)) {
            this.timeSlotMap.put(id, timeSlot);
            return Optional.of(timeSlot);
        }
        return Optional.empty();
    }

    public Optional<TimeSlotEntity> findById(Long id) {
        System.out.println("Invoking find TimeSlot by id");
        return Optional.ofNullable(this.timeSlotMap.get(id));
    }

    public List<TimeSlotEntity> findAll() {
        System.out.println("Invoking list TimeSlots");
        return new ArrayList<>(timeSlotMap.values());
    }

    public boolean delete(Long id) {
        if (this.timeSlotMap.containsKey(id)) {
            this.timeSlotMap.remove(id);
            return true;
        }
        return false;
    }
}

package co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces;

import co.edu.unicauca.asae.time_slot_rest.facade.dto.TimeSlotDTO;
import java.util.List;

public interface ITimeSlotService {
    List<TimeSlotDTO> findAll();
    TimeSlotDTO findById(Long id);
    TimeSlotDTO save(TimeSlotDTO timeSlotDTO);
    TimeSlotDTO update(Long id, TimeSlotDTO timeSlotDTO);
    void deleteById(Long id);
}
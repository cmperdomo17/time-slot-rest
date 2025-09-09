package co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces;

import co.edu.unicauca.asae.time_slot_rest.facade.dto.CourseDTO;
import java.util.List;

public interface ICourseService {
    List<CourseDTO> findAll();
    CourseDTO findById(Long id);
}
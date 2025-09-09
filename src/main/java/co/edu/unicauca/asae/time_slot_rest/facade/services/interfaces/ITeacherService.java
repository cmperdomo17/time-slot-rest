package co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces;

import co.edu.unicauca.asae.time_slot_rest.facade.dto.TeacherDTO;
import java.util.List;

public interface ITeacherService {
    List<TeacherDTO> findAll();
    TeacherDTO findById(Long id);
}
package co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces;

import co.edu.unicauca.asae.time_slot_rest.facade.dto.SubjectDTO;
import java.util.List;

public interface ISubjectService {
    List<SubjectDTO> findAll();
    SubjectDTO findById(Long id);
}
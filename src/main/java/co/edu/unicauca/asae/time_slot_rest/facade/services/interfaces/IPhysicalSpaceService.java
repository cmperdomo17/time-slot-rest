package co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces;

import co.edu.unicauca.asae.time_slot_rest.facade.dto.PhysicalSpaceDTO;
import java.util.List;

public interface IPhysicalSpaceService {
    List<PhysicalSpaceDTO> findAll();
    PhysicalSpaceDTO findById(Long id);
}
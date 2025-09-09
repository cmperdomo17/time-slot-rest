package co.edu.unicauca.asae.time_slot_rest.facade.services.implementations;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.PhysicalSpaceEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.PhysicalSpaceRepository;
import co.edu.unicauca.asae.time_slot_rest.exception.ResourceNotFoundException;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.PhysicalSpaceDTO;
import co.edu.unicauca.asae.time_slot_rest.facade.mapper.PhysicalSpaceMapper;
import co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces.IPhysicalSpaceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PhysicalSpaceServiceImpl implements IPhysicalSpaceService {
    
    private final PhysicalSpaceRepository physicalSpaceRepository;
    private final PhysicalSpaceMapper.PhysicalSpaceMapperBean physicalSpaceMapper;
    
    @Override
    public List<PhysicalSpaceDTO> findAll() {
        log.info("Finding all physical spaces");
        return physicalSpaceRepository.findAll().stream()
                .map(space -> physicalSpaceMapper.toDTO(space))
                .collect(Collectors.toList());
    }
    
    @Override
    public PhysicalSpaceDTO findById(Long id) {
        log.info("Finding physical space with id {}", id);
        PhysicalSpaceEntity physicalSpace = physicalSpaceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PhysicalSpace not found with id: " + id));
        return physicalSpaceMapper.toDTO(physicalSpace);
    }
}
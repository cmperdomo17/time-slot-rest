package co.edu.unicauca.asae.time_slot_rest.facade.services.implementations;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.TimeSlotRepository;
import co.edu.unicauca.asae.time_slot_rest.exception.ResourceNotFoundException;
import co.edu.unicauca.asae.time_slot_rest.facade.chain.TimeSlotValidator;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.TimeSlotDTO;
import co.edu.unicauca.asae.time_slot_rest.facade.mapper.TimeSlotMapper;
import co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces.ITimeSlotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TimeSlotServiceImpl implements ITimeSlotService {
    
    private final TimeSlotRepository timeSlotRepository;
    private final TimeSlotMapper.TimeSlotMapperBean timeSlotMapper;
    private final TimeSlotValidator timeSlotValidationChain;
    
    @Override
    public List<TimeSlotDTO> findAll() {
        log.info("Finding all time slots");
        return timeSlotRepository.findAll().stream()
                .map(timeSlot -> timeSlotMapper.toDTO(timeSlot))
                .collect(Collectors.toList());
    }
    
    @Override
    public TimeSlotDTO findById(Long id) {
        log.info("Finding time slot with id {}", id);
        TimeSlotEntity timeSlot = timeSlotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Time slot not found with id: " + id));
        return timeSlotMapper.toDTO(timeSlot);
    }
    
    @Override
    public TimeSlotDTO save(TimeSlotDTO timeSlotDTO) {
        log.info("Saving new time slot");
        
        if (timeSlotDTO.getId() == null) {
            timeSlotDTO.setId(generateNextId());
        }
        
        TimeSlotEntity entity = timeSlotMapper.toEntity(timeSlotDTO);
        
        // Apply Chain of Responsibility
        try {
            timeSlotValidationChain.validate(entity, null);
            log.debug("All validations passed for new time slot");
        } catch (Exception e) {
            log.error("Validation failed for new time slot: {}", e.getMessage());
            throw e;
        }
        
        TimeSlotEntity savedEntity = timeSlotRepository.save(entity);
        log.info("Time slot saved with id {}", savedEntity.getId());
        return timeSlotMapper.toDTO(savedEntity);
    }
    
    @Override
    public TimeSlotDTO update(Long id, TimeSlotDTO timeSlotDTO) {
        log.info("Updating time slot with id {}", id);
        
        timeSlotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Time slot not found with id: " + id));
        
        timeSlotDTO.setId(id);
        
        TimeSlotEntity entity = timeSlotMapper.toEntity(timeSlotDTO);
        
        try {
            timeSlotValidationChain.validate(entity, id);
            log.debug("All validations passed for time slot update with id {}", id);
        } catch (Exception e) {
            log.error("Validation failed for time slot update with id {}: {}", id, e.getMessage());
            throw e;
        }
        
        TimeSlotEntity updatedEntity = timeSlotRepository.update(id, entity)
                .orElseThrow(() -> new ResourceNotFoundException("Failed to update time slot with id: " + id));
        
        log.info("Time slot updated with id {}", id);
        return timeSlotMapper.toDTO(updatedEntity);
    }
    
    @Override
    public void deleteById(Long id) {
        log.info("Deleting time slot with id {}", id);
        
        timeSlotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Time slot not found with id: " + id));
        
        boolean deleted = timeSlotRepository.delete(id);
        if (!deleted) {
            throw new RuntimeException("Failed to delete time slot with id: " + id);
        }
        
        log.info("Time slot deleted with id {}", id);
    }

    private Long generateNextId() {
        List<TimeSlotEntity> allTimeSlots = timeSlotRepository.findAll();
        if (allTimeSlots.isEmpty()) {
            return 1L;
        }
        
        return allTimeSlots.stream()
                .mapToLong(TimeSlotEntity::getId)
                .max()
                .orElse(0L) + 1L;
    }
}
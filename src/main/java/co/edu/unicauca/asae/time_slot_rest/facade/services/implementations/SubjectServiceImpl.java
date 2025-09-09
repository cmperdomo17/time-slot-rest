package co.edu.unicauca.asae.time_slot_rest.facade.services.implementations;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.SubjectEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.SubjectRepository;
import co.edu.unicauca.asae.time_slot_rest.exception.ResourceNotFoundException;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.SubjectDTO;
import co.edu.unicauca.asae.time_slot_rest.facade.mapper.SubjectMapper;
import co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces.ISubjectService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SubjectServiceImpl implements ISubjectService {
    
    private final SubjectRepository subjectRepository;
    private final SubjectMapper.SubjectMapperBean subjectMapper;
    
    @Override
    public List<SubjectDTO> findAll() {
        log.info("Finding all subjects");
        return subjectRepository.findAll().stream()
                .map(subject -> subjectMapper.toDTO(subject))
                .collect(Collectors.toList());
    }
    
    @Override
    public SubjectDTO findById(Long id) {
        log.info("Finding subject with id {}", id);
        SubjectEntity subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));
        return subjectMapper.toDTO(subject);
    }
}
package co.edu.unicauca.asae.time_slot_rest.facade.services.implementations;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TeacherEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.TeacherRepository;
import co.edu.unicauca.asae.time_slot_rest.exception.ResourceNotFoundException;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.TeacherDTO;
import co.edu.unicauca.asae.time_slot_rest.facade.mapper.TeacherMapper;
import co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces.ITeacherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TeacherServiceImpl implements ITeacherService {
    
    private final TeacherRepository teacherRepository;
    private final TeacherMapper.TeacherMapperBean teacherMapper;
    
    @Override
    public List<TeacherDTO> findAll() {
        log.info("Finding all teachers");
        return teacherRepository.findAll().stream()
                .map(teacher -> teacherMapper.toDTO(teacher))
                .collect(Collectors.toList());
    }
    
    @Override
    public TeacherDTO findById(Long id) {
        log.info("Finding teacher with id {}", id);
        TeacherEntity teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + id));
        return teacherMapper.toDTO(teacher);
    }
}

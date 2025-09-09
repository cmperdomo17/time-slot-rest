package co.edu.unicauca.asae.time_slot_rest.facade.services.implementations;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.CourseEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.repository.CourseRepository;
import co.edu.unicauca.asae.time_slot_rest.exception.ResourceNotFoundException;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.CourseDTO;
import co.edu.unicauca.asae.time_slot_rest.facade.mapper.CourseMapper;
import co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces.ICourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseServiceImpl implements ICourseService {
    
    private final CourseRepository courseRepository;
    private final CourseMapper.CourseMapperBean courseMapper;
    
    @Override
    public List<CourseDTO> findAll() {
        log.info("Finding all courses");
        return courseRepository.findAll().stream()
                .map(course -> courseMapper.toDTO(course))
                .collect(Collectors.toList());
    }
    
    @Override
    public CourseDTO findById(Long id) {
        log.info("Finding course with id {}", id);
        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        return courseMapper.toDTO(course);
    }
}
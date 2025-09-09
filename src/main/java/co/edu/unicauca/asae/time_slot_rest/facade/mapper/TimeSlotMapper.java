package co.edu.unicauca.asae.time_slot_rest.facade.mapper;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TimeSlotEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.CourseEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.PhysicalSpaceEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TeacherEntity;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.TimeSlotDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class TimeSlotMapper {
    
    @Bean
    public TimeSlotMapperBean createTimeSlotMapperBean() {
        return new TimeSlotMapperBean();
    }

    public static class TimeSlotMapperBean {
        
        public TimeSlotDTO toDTO(TimeSlotEntity entity) {
            if (entity == null) return null;
            
            TimeSlotDTO dto = new TimeSlotDTO();
            dto.setId(entity.getId());
            dto.setDay(entity.getDay());
            dto.setStartTime(entity.getStartTime());
            dto.setEndTime(entity.getEndTime());
            dto.setCourseId(entity.getCourse() != null ? entity.getCourse().getId() : null);
            dto.setPhysicalSpaceId(entity.getPhysicalSpace() != null ? entity.getPhysicalSpace().getId() : null);
            
            if (entity.getTeachers() != null) {
                dto.setTeacherIds(entity.getTeachers().stream()
                        .map(TeacherEntity::getId)
                        .collect(Collectors.toList()));
            }
            
            return dto;
        }
        
        public TimeSlotEntity toEntity(TimeSlotDTO dto) {
            if (dto == null) return null;
            
            TimeSlotEntity entity = new TimeSlotEntity();
            entity.setId(dto.getId());
            entity.setDay(dto.getDay());
            entity.setStartTime(dto.getStartTime());
            entity.setEndTime(dto.getEndTime());

            if (dto.getCourseId() != null) {
                CourseEntity course = new CourseEntity();
                course.setId(dto.getCourseId());
                entity.setCourse(course);
            }
            
            if (dto.getPhysicalSpaceId() != null) {
                PhysicalSpaceEntity physicalSpace = new PhysicalSpaceEntity();
                physicalSpace.setId(dto.getPhysicalSpaceId());
                entity.setPhysicalSpace(physicalSpace);
            }
            
            if (dto.getTeacherIds() != null) {
                List<TeacherEntity> teachers = dto.getTeacherIds().stream()
                        .map(teacherId -> {
                            TeacherEntity teacher = new TeacherEntity();
                            teacher.setId(teacherId);
                            return teacher;
                        })
                        .collect(Collectors.toList());
                entity.setTeachers(teachers);
            }
            
            return entity;
        }
    }
}
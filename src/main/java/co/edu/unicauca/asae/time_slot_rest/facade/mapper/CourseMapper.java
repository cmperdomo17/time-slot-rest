package co.edu.unicauca.asae.time_slot_rest.facade.mapper;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.CourseEntity;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.CourseDTO;

@Configuration
public class CourseMapper {
    
    @Bean
    public CourseMapperBean createCourseMapperBean() {
        return new CourseMapperBean();
    }
    
    public static class CourseMapperBean {
        
        public CourseDTO toDTO(CourseEntity entity) {
            if (entity == null) return null;
            
            CourseDTO dto = new CourseDTO();
            dto.setId(entity.getId());
            dto.setCode(entity.getCode());
            dto.setSemester(entity.getSemester());
            dto.setGroup(entity.getGroup());
            dto.setSubject(entity.getSubject());
            dto.setSchedules(entity.getSchedules());
            return dto;
        }
        
        public CourseEntity toEntity(CourseDTO dto) {
            if (dto == null) return null;
            
            CourseEntity entity = new CourseEntity();
            entity.setId(dto.getId());
            entity.setCode(dto.getCode());
            entity.setSemester(dto.getSemester());
            entity.setGroup(dto.getGroup());
            entity.setSubject(dto.getSubject());
            entity.setSchedules(dto.getSchedules());
            
            return entity;
        }
    }
}

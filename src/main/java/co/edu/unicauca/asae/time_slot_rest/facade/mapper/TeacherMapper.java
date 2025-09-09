package co.edu.unicauca.asae.time_slot_rest.facade.mapper;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TeacherEntity;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.TeacherDTO;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TeacherMapper {
    
    @Bean
    public TeacherMapperBean createTeacherMapperBean() {
        return new TeacherMapperBean();
    }
    
    public static class TeacherMapperBean {
        
        public TeacherDTO toDTO(TeacherEntity entity) {
            if (entity == null) return null;
            
            TeacherDTO dto = new TeacherDTO();
            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dto.setLastName(entity.getLastName());
            dto.setEmail(entity.getEmail());
            // Remove department mapping as it doesn't exist in TeacherEntity
            // Remove active mapping as it doesn't exist in TeacherEntity
            return dto;
        }
        
        public TeacherEntity toEntity(TeacherDTO dto) {
            if (dto == null) return null;
            
            TeacherEntity entity = new TeacherEntity();
            entity.setId(dto.getId());
            entity.setName(dto.getName());
            entity.setLastName(dto.getLastName());
            entity.setEmail(dto.getEmail());
            return entity;
        }
    }
}
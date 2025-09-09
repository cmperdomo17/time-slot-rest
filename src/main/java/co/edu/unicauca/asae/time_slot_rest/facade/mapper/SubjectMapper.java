package co.edu.unicauca.asae.time_slot_rest.facade.mapper;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.SubjectEntity;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.SubjectDTO;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SubjectMapper {
    
    @Bean
    public SubjectMapperBean createSubjectMapperBean() {
        return new SubjectMapperBean();
    }
    
    public static class SubjectMapperBean {
        
        public SubjectDTO toDTO(SubjectEntity entity) {
            if (entity == null) return null;
            
            SubjectDTO dto = new SubjectDTO();
            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dto.setCredits(entity.getCredits());
            dto.setAcademicProgram(entity.getAcademicProgram());
            dto.setCourseList(entity.getCourseList());
            return dto;
        }
        
        public SubjectEntity toEntity(SubjectDTO dto) {
            if (dto == null) return null;
            
            SubjectEntity entity = new SubjectEntity();
            entity.setId(dto.getId());
            entity.setName(dto.getName());
            entity.setCredits(dto.getCredits());
            entity.setAcademicProgram(dto.getAcademicProgram());
            entity.setCourseList(dto.getCourseList());
            return entity;
        }
    }
}
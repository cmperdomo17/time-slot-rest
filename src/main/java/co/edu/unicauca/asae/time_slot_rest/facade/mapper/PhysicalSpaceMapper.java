package co.edu.unicauca.asae.time_slot_rest.facade.mapper;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.PhysicalSpaceEntity;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.PhysicalSpaceDTO;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PhysicalSpaceMapper {
    
    @Bean
    public PhysicalSpaceMapperBean createPhysicalSpaceMapperBean() {
        return new PhysicalSpaceMapperBean();
    }
    
    public static class PhysicalSpaceMapperBean {
        
        public PhysicalSpaceDTO toDTO(PhysicalSpaceEntity entity) {
            if (entity == null) return null;
            
            PhysicalSpaceDTO dto = new PhysicalSpaceDTO();
            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dto.setType(entity.getType());
            dto.setCapacity(entity.getCapacity());
            dto.setActive(entity.isActive());
            return dto;
        }
        
        public PhysicalSpaceEntity toEntity(PhysicalSpaceDTO dto) {
            if (dto == null) return null;
            
            PhysicalSpaceEntity entity = new PhysicalSpaceEntity();
            entity.setId(dto.getId());
            entity.setName(dto.getName());
            entity.setType(dto.getType());
            entity.setCapacity(dto.getCapacity());
            entity.setActive(dto.isActive());
            return entity;
        }
    }
}
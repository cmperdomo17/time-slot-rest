package co.edu.unicauca.asae.time_slot_rest.dataaccess.repository;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.PhysicalSpaceEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository("physicalSpaceRepository")
public class PhysicalSpaceRepository {

    private final Map<Long, PhysicalSpaceEntity> physicalSpaceMap;

    public PhysicalSpaceRepository() {
        this.physicalSpaceMap = new HashMap<>();
        loadPhysicalSpaces();
    }

    private void loadPhysicalSpaces() {
        PhysicalSpaceEntity space1 = new PhysicalSpaceEntity();
        space1.setId(1L);
        space1.setName("Aula 101");
        space1.setCapacity(30);
        space1.setActive(true);
        physicalSpaceMap.put(1L, space1);
        
        PhysicalSpaceEntity space2 = new PhysicalSpaceEntity();
        space2.setId(2L);
        space2.setName("Aula 102");
        space2.setCapacity(25);
        space2.setActive(true);
        physicalSpaceMap.put(2L, space2);
        
        PhysicalSpaceEntity space3 = new PhysicalSpaceEntity();
        space3.setId(999L);
        space3.setName("Aula en mantenimiento");
        space3.setCapacity(20);
        space3.setActive(false);
        physicalSpaceMap.put(999L, space3);
    }

    public Optional<PhysicalSpaceEntity> findById(Long id) {
        System.out.println("Invoking find PhysicalSpace by id");
        return Optional.ofNullable(physicalSpaceMap.get(id));
    }

    public List<PhysicalSpaceEntity> findAll() {
        System.out.println("Invoking list PhysicalSpaces");
        return new ArrayList<>(physicalSpaceMap.values());
    }
}

package co.edu.unicauca.asae.time_slot_rest.dataaccess.repository;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.TeacherEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository("teacherRepository")
public class TeacherRepository {

    private final Map<Long, TeacherEntity> teacherMap;

    public TeacherRepository() {
        this.teacherMap = new HashMap<>();
        loadTeachers();
    }

    private void loadTeachers() {
        TeacherEntity teacher1 = new TeacherEntity();
        teacher1.setId(1L);
        teacher1.setName("Dr. Juan Pérez");
        teacher1.setEmail("juan.perez@unicauca.edu.co");
        teacherMap.put(1L, teacher1);
        
        TeacherEntity teacher2 = new TeacherEntity();
        teacher2.setId(2L);
        teacher2.setName("Dra. María García");
        teacher2.setEmail("maria.garcia@unicauca.edu.co");
        teacherMap.put(2L, teacher2);
        
        TeacherEntity teacher3 = new TeacherEntity();
        teacher3.setId(3L);
        teacher3.setName("Dr. Carlos López");
        teacher3.setEmail("carlos.lopez@unicauca.edu.co");
        teacherMap.put(3L, teacher3);    }

    public Optional<TeacherEntity> findById(Long id) {
        System.out.println("Invoking find Teacher by id");
        return Optional.ofNullable(teacherMap.get(id));
    }

    public List<TeacherEntity> findAll() {
        System.out.println("Invoking list Teachers");
        return new ArrayList<>(teacherMap.values());
    }
}

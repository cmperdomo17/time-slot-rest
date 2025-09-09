package co.edu.unicauca.asae.time_slot_rest.dataaccess.repository;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.SubjectEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository("subjectRepository")
public class SubjectRepository {

    private final Map<Long, SubjectEntity> subjectMap;

    public SubjectRepository() {
        this.subjectMap = new HashMap<>();
        loadSubjects();
    }

    private void loadSubjects() {
        subjectMap.put(1L, new SubjectEntity(1L, "Mathematics", 3, "Computer Science", new ArrayList<>()));
        subjectMap.put(2L, new SubjectEntity(2L, "Physics", 4, "Engineering", new ArrayList<>()));
    }

    public Optional<SubjectEntity> findById(Long id) {
        System.out.println("Invoking find Subject by id");
        return Optional.ofNullable(subjectMap.get(id));
    }

    public List<SubjectEntity> findAll() {
        System.out.println("Invoking list Subjects");
        return new ArrayList<>(subjectMap.values());
    }
}

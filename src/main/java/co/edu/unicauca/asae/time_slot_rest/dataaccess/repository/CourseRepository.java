package co.edu.unicauca.asae.time_slot_rest.dataaccess.repository;

import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.CourseEntity;
import co.edu.unicauca.asae.time_slot_rest.dataaccess.model.SubjectEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository("courseRepository")
public class CourseRepository {

    private final Map<Long, CourseEntity> courseMap;

    public CourseRepository() {
        this.courseMap = new HashMap<>();
        loadCourses();
    }

    private void loadCourses() {
        SubjectEntity mathematics = new SubjectEntity(1L, "Mathematics", 3, "Engineering", new ArrayList<>());
        SubjectEntity physics = new SubjectEntity(2L, "Physics", 4, "Engineering", new ArrayList<>());
        
        courseMap.put(1L, new CourseEntity(1L, "MATH101", mathematics, 1, "A", new ArrayList<>()));
        courseMap.put(2L, new CourseEntity(2L, "MATH201", mathematics, 3, "B", new ArrayList<>()));
        courseMap.put(3L, new CourseEntity(3L, "PHYS101", physics, 2, "A", new ArrayList<>()));
        courseMap.put(4L, new CourseEntity(4L, "PHYS201", physics, 4, "C", new ArrayList<>()));
    }

    public Optional<CourseEntity> findById(Long id) {
        System.out.println("Invoking find Course by id");
        return Optional.ofNullable(courseMap.get(id));
    }

    public List<CourseEntity> findAll() {
        System.out.println("Invoking list Courses");
        return new ArrayList<>(courseMap.values());
    }
    
    public boolean existsById(Long id) {
        return courseMap.containsKey(id);
    }
}
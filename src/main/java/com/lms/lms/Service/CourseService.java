package com.lms.lms.Service;

import com.lms.lms.DTO.CourseDTO;
import com.lms.lms.Model.Course;
import com.lms.lms.Repos.CourseRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepo repository;
    private final CourseSearchTree searchTree = new CourseSearchTree();

    public CourseService(CourseRepo repository) {
        this.repository = repository;
        buildSearchTree();
    }

    private void buildSearchTree() {
        List<Course> allCourses = repository.findAll();
        for (Course course : allCourses) {
            searchTree.insert(course.getTitle(), course);
        }
    }

    public List<CourseDTO> getAllCourses() {
        return toDtoList(repository.findAll());
    }

    public CourseDTO getCourseById(Long id) {
        Course entity = repository.findById(id).orElse(null);
        return entity != null ? toDto(entity) : null;
    }

    public CourseDTO saveCourse(CourseDTO dto) {
        Course saved = repository.save(toEntity(dto));
        searchTree.insert(saved.getTitle(), saved);
        return toDto(saved);
    }

    public CourseDTO updateCourse(Long id, CourseDTO DTO) {
        if (!repository.existsById(id)) return null;
        Course updated = toEntity(DTO);
        updated.setId(id);
        Course saved = repository.save(updated);
        searchTree.insert(saved.getTitle(), saved);
        return toDto(saved);
    }

    public void deleteCourse(Long id) {
        repository.deleteById(id);
        // Optional: rebuild tree if needed
    }

    public List<CourseDTO> searchCourses(String query) {
        return toDtoList(searchTree.search(query));
    }

    // 🔁 Mapping helpers
    private CourseDTO toDto(Course e) {
        return new CourseDTO(
                e.getId(),
                e.getTitle(),
                e.getDescription(),
                e.getLevel(),
                e.getImageUrl(),
                new ArrayList<>(e.getTags()),
                new ArrayList<>(e.getPrerequisites())
        );
    }

    private Course toEntity(CourseDTO d) {
        Course e = new Course();
        e.setId(d.getId());
        e.setTitle(d.getTitle());
        e.setDescription(d.getDescription());
        e.setLevel(d.getLevel());
        e.setImageUrl(d.getImageUrl());
        e.setTags(d.getTags());
        e.setPrerequisites(d.getPrerequisites());
        return e;
    }

    private List<CourseDTO> toDtoList(List<Course> entities) {
        List<CourseDTO> dtos = new ArrayList<>();
        for (Course e : entities) {
            dtos.add(toDto(e));
        }
        return dtos;
    }
}
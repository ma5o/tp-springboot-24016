package com.supnum.tp.controller;

import com.supnum.tp.entity.Course;
import com.supnum.tp.repository.CourseRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping
    public List<Course> getAll() {
        return courseRepository.findAll();
    }

    @GetMapping("/{id}")
    public Course getById(@PathVariable Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé avec l'id : " + id));
    }

    @PostMapping
    public ResponseEntity<Course> create(@RequestBody @Valid Course course) {
        return ResponseEntity.status(201).body(courseRepository.save(course));
    }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @RequestBody @Valid Course updated) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé avec l'id : " + id));
        course.setTitle(updated.getTitle());
        return courseRepository.save(course);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Cours non trouvé avec l'id : " + id);
        }
        courseRepository.deleteById(id);
        return ResponseEntity.ok("Cours supprimé avec succès");
    }
}

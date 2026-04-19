package com.supnum.tp.controller;

import com.supnum.tp.dto.StudentDTO;
import com.supnum.tp.entity.Student;
import com.supnum.tp.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // ─────────────────────────────────────────────
    // GET /students  →  Liste de tous les étudiants
    // ─────────────────────────────────────────────
    @GetMapping
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    // ─────────────────────────────────────────────
    // GET /students/page?page=0&size=5  →  Pagination
    // ─────────────────────────────────────────────
    @GetMapping("/page")
    public Page<Student> getAllPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name"));
        return studentRepository.findAll(pageable);
    }

    // ─────────────────────────────────────────────
    // GET /students/search?name=Ali  →  Recherche par nom
    // ─────────────────────────────────────────────
    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    // ─────────────────────────────────────────────
    // GET /students/{id}  →  Récupérer un étudiant
    // ─────────────────────────────────────────────
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'id : " + id));
    }

    // ─────────────────────────────────────────────
    // POST /students  →  Créer un étudiant (via DTO)
    // ─────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<Student> create(@RequestBody @Valid StudentDTO dto) {
        Student student = new Student(dto.getName(), dto.getEmail());
        Student saved = studentRepository.save(student);
        return ResponseEntity.status(201).body(saved);
    }

    // ─────────────────────────────────────────────
    // PUT /students/{id}  →  Modifier un étudiant
    // ─────────────────────────────────────────────
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody @Valid StudentDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'id : " + id));

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        return studentRepository.save(student);
    }

    // ─────────────────────────────────────────────
    // DELETE /students/{id}  →  Supprimer un étudiant
    // ─────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Étudiant non trouvé avec l'id : " + id);
        }
        studentRepository.deleteById(id);
        return ResponseEntity.ok("Étudiant supprimé avec succès");
    }
}

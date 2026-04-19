package com.supnum.tp.repository;

import com.supnum.tp.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Recherche par nom (exact)
    List<Student> findByName(String name);

    // Recherche par nom (contient, insensible à la casse) — pour GET /students/search?name=Ali
    List<Student> findByNameContainingIgnoreCase(String name);

    // Pagination
    Page<Student> findAll(Pageable pageable);
}

package com.supnum.tp.repository;

import com.supnum.tp.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Recherche par nom (exact)
    List<Student> findByName(String name);

    // Recherche par nom (insensible à la casse, contient)
    List<Student> findByNameContainingIgnoreCase(String name);

    // Recherche par email
    Optional<Student> findByEmail(String email);

    // Vérifier si un email existe déjà
    boolean existsByEmail(String email);

    // Pagination avec recherche par nom
    Page<Student> findByNameContainingIgnoreCase(String name, Pageable pageable);
}

package com.supnum.tp.service;

import com.supnum.tp.dto.StudentDTO;
import com.supnum.tp.entity.Student;
import com.supnum.tp.exception.ResourceNotFoundException;
import com.supnum.tp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service pour la gestion des étudiants.
 *
 * @Transactional : garantit l'intégrité des opérations en base de données.
 * Si une erreur survient, toute la transaction est annulée (rollback).
 */
@Service
@Transactional
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Récupérer tous les étudiants
    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    // Récupérer avec pagination
    @Transactional(readOnly = true)
    public Page<Student> findAll(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    // Récupérer un étudiant par ID
    @Transactional(readOnly = true)
    public Student findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant", id));
    }

    // Créer un étudiant depuis un DTO
    public Student create(StudentDTO dto) {
        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Un étudiant avec l'email " + dto.getEmail() + " existe déjà");
        }
        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        return studentRepository.save(student);
    }

    // Modifier un étudiant existant
    public Student update(Long id, StudentDTO dto) {
        Student student = findById(id);

        // Vérifier si le nouvel email appartient à un autre étudiant
        studentRepository.findByEmail(dto.getEmail()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new RuntimeException("L'email " + dto.getEmail() + " est déjà utilisé");
            }
        });

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        return studentRepository.save(student);
    }

    // Supprimer un étudiant
    public void delete(Long id) {
        Student student = findById(id);
        studentRepository.delete(student);
    }

    // Recherche par nom
    @Transactional(readOnly = true)
    public List<Student> searchByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    // Recherche par nom avec pagination
    @Transactional(readOnly = true)
    public Page<Student> searchByName(String name, Pageable pageable) {
        return studentRepository.findByNameContainingIgnoreCase(name, pageable);
    }
}

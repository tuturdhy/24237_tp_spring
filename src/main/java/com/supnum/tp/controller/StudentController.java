package com.supnum.tp.controller;

import com.supnum.tp.dto.StudentDTO;
import com.supnum.tp.entity.Student;
import com.supnum.tp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST pour la gestion des étudiants.
 *
 * @RestController = @Controller + @ResponseBody
 *   → Toutes les méthodes retournent directement du JSON
 *
 * @Controller seul → utilisé pour les vues (Thymeleaf, JSP...)
 *   → nécessite @ResponseBody sur chaque méthode pour retourner du JSON
 */
@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // GET /students → Liste tous les étudiants
    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        List<Student> students = studentService.findAll();
        return ResponseEntity.ok(students);
    }

    // GET /students?page=0&size=5&sort=name → Liste paginée
    @GetMapping("/page")
    public ResponseEntity<Page<Student>> getAllPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sort) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        Page<Student> students = studentService.findAll(pageable);
        return ResponseEntity.ok(students);
    }

    // GET /students/{id} → Récupérer un étudiant par ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        Student student = studentService.findById(id);
        return ResponseEntity.ok(student);
    }

    // GET /students/search?name=Ali → Recherche par nom
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchByName(@RequestParam String name) {
        List<Student> students = studentService.searchByName(name);
        return ResponseEntity.ok(students);
    }

    // POST /students → Créer un étudiant
    @PostMapping
    public ResponseEntity<Student> create(@RequestBody @Valid StudentDTO studentDTO) {
        Student created = studentService.create(studentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /students/{id} → Modifier un étudiant
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(
            @PathVariable Long id,
            @RequestBody @Valid StudentDTO studentDTO) {
        Student updated = studentService.update(id, studentDTO);
        return ResponseEntity.ok(updated);
    }

    // DELETE /students/{id} → Supprimer un étudiant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

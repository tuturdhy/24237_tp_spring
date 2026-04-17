package com.supnum.tp.controller;

import com.supnum.tp.dto.CourseDTO;
import com.supnum.tp.entity.Course;
import com.supnum.tp.entity.Student;
import com.supnum.tp.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // GET /courses → Liste tous les cours
    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        return ResponseEntity.ok(courseService.findAll());
    }

    // GET /courses/{id} → Récupérer un cours par ID
    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.findById(id));
    }

    // POST /courses → Créer un cours
    @PostMapping
    public ResponseEntity<Course> create(@RequestBody @Valid CourseDTO courseDTO) {
        Course created = courseService.create(courseDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /courses/{id} → Modifier un cours
    @PutMapping("/{id}")
    public ResponseEntity<Course> update(
            @PathVariable Long id,
            @RequestBody @Valid CourseDTO courseDTO) {
        return ResponseEntity.ok(courseService.update(id, courseDTO));
    }

    // DELETE /courses/{id} → Supprimer un cours
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // POST /courses/{courseId}/enroll/{studentId} → Inscrire un étudiant
    @PostMapping("/{courseId}/enroll/{studentId}")
    public ResponseEntity<Student> enrollStudent(
            @PathVariable Long courseId,
            @PathVariable Long studentId) {
        Student student = courseService.enrollStudent(courseId, studentId);
        return ResponseEntity.ok(student);
    }

    // DELETE /courses/{courseId}/unenroll/{studentId} → Désinscrire un étudiant
    @DeleteMapping("/{courseId}/unenroll/{studentId}")
    public ResponseEntity<Student> unenrollStudent(
            @PathVariable Long courseId,
            @PathVariable Long studentId) {
        Student student = courseService.unenrollStudent(courseId, studentId);
        return ResponseEntity.ok(student);
    }
}

package com.supnum.tp.service;

import com.supnum.tp.dto.CourseDTO;
import com.supnum.tp.entity.Course;
import com.supnum.tp.entity.Student;
import com.supnum.tp.exception.ResourceNotFoundException;
import com.supnum.tp.repository.CourseRepository;
import com.supnum.tp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Transactional(readOnly = true)
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Course findById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cours", id));
    }

    public Course create(CourseDTO dto) {
        Course course = new Course();
        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        return courseRepository.save(course);
    }

    public Course update(Long id, CourseDTO dto) {
        Course course = findById(id);
        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        return courseRepository.save(course);
    }

    public void delete(Long id) {
        Course course = findById(id);
        courseRepository.delete(course);
    }

    // Inscrire un étudiant à un cours (ManyToMany)
    public Student enrollStudent(Long courseId, Long studentId) {
        Course course = findById(courseId);
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant", studentId));

        if (!student.getCourses().contains(course)) {
            student.getCourses().add(course);
            studentRepository.save(student);
        }
        return student;
    }

    // Désinscrire un étudiant d'un cours
    public Student unenrollStudent(Long courseId, Long studentId) {
        Course course = findById(courseId);
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant", studentId));

        student.getCourses().remove(course);
        return studentRepository.save(student);
    }
}

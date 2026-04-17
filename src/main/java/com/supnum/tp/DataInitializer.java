package com.supnum.tp;

import com.supnum.tp.entity.Course;
import com.supnum.tp.entity.Student;
import com.supnum.tp.repository.CourseRepository;
import com.supnum.tp.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Initialise la base de données avec des données de test au démarrage.
 */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(StudentRepository studentRepo, CourseRepository courseRepo) {
        return args -> {

            // Créer des cours
            Course java = new Course();
            java.setTitle("Java Avancé");
            java.setDescription("Programmation orientée objet avec Java 17");

            Course spring = new Course();
            spring.setTitle("Spring Boot");
            spring.setDescription("Développement d'API REST avec Spring Boot");

            Course sql = new Course();
            sql.setTitle("Bases de données SQL");
            sql.setDescription("PostgreSQL, MySQL et JPA/Hibernate");

            courseRepo.saveAll(List.of(java, spring, sql));

            // Créer des étudiants
            Student ali = new Student();
            ali.setName("Ali Ould Ahmed");
            ali.setEmail("ali@supnum.mr");
            ali.setCourses(List.of(java, spring));

            Student fatima = new Student();
            fatima.setName("Fatima Mint Mohamed");
            fatima.setEmail("fatima@supnum.mr");
            fatima.setCourses(List.of(spring, sql));

            Student ibra = new Student();
            ibra.setName("Ibrahim Diallo");
            ibra.setEmail("ibrahim@supnum.mr");
            ibra.setCourses(List.of(java, sql));

            studentRepo.saveAll(List.of(ali, fatima, ibra));

            System.out.println("====================================");
            System.out.println("  Données de test initialisées ✓");
            System.out.println("  3 étudiants  |  3 cours créés");
            System.out.println("  API disponible sur http://localhost:8080");
            System.out.println("  Console H2   sur http://localhost:8080/h2-console");
            System.out.println("====================================");
        };
    }
}

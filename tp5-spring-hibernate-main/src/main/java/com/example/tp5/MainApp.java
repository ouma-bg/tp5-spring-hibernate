package com.example.tp5;

import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;
import com.example.tp5.config.AppConfig;
import com.example.tp5.entity.Student;
import com.example.tp5.service.StudentService;
import java.util.List;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {
        try {
            runCrudDemo();
        } finally {
            AbandonedConnectionCleanupThread.checkedShutdown();
        }
    }

    private static void runCrudDemo() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            StudentService studentService = context.getBean(StudentService.class);

            System.out.println("=== CREATE ===");
            Student student = new Student("Sara", "Alaoui", "sara.alaoui@example.com");
            Long id = studentService.createStudent(student);
            System.out.println("Student created with id: " + id);

            System.out.println("\n=== READ BY ID ===");
            Student foundStudent = studentService.getStudentById(id);
            System.out.println(foundStudent);

            System.out.println("\n=== UPDATE ===");
            studentService.updateStudent(id, "Sara", "Bennani", "sara.bennani@example.com");
            System.out.println(studentService.getStudentById(id));

            System.out.println("\n=== READ ALL ===");
            List<Student> students = studentService.getAllStudents();
            students.forEach(System.out::println);

            System.out.println("\n=== DELETE ===");
            studentService.deleteStudent(id);
            System.out.println("Student deleted");

            System.out.println("\n=== READ ALL AFTER DELETE ===");
            studentService.getAllStudents().forEach(System.out::println);
        }
    }
}

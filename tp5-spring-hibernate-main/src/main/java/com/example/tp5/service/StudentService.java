package com.example.tp5.service;

import com.example.tp5.dao.StudentDao;
import com.example.tp5.entity.Student;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudentService {

    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public Long createStudent(Student student) {
        return studentDao.create(student);
    }

    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return studentDao.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentDao.findAll();
    }

    public void updateStudent(Long id, String firstName, String lastName, String email) {
        Student student = studentDao.findById(id);
        if (student != null) {
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setEmail(email);
            studentDao.update(student);
        }
    }

    public void deleteStudent(Long id) {
        Student student = studentDao.findById(id);
        if (student != null) {
            studentDao.delete(student);
        }
    }
}

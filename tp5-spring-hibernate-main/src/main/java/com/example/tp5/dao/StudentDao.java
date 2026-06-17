package com.example.tp5.dao;

import com.example.tp5.entity.Student;
import java.util.List;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDao {

    private final SessionFactory sessionFactory;

    public StudentDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Long create(Student student) {
        sessionFactory.getCurrentSession().persist(student);
        return student.getId();
    }

    public Student findById(Long id) {
        return sessionFactory.getCurrentSession().get(Student.class, id);
    }

    public List<Student> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Student", Student.class)
                .getResultList();
    }

    public void update(Student student) {
        sessionFactory.getCurrentSession().merge(student);
    }

    public void delete(Student student) {
        sessionFactory.getCurrentSession().remove(student);
    }
}

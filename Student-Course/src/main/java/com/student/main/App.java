package com.student.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


import com.student.entity.Student;
import com.student.util.InputUtil;
import com.student.util.MapperUtil;

public class App {
    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(com.student.entity.Student.class);
        configuration.addAnnotatedClass(com.student.entity.Course.class);
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        Student studentDTO = InputUtil.getStudentInput();
        Student student = MapperUtil.mapToEntity(studentDTO);
        session.persist(student);
        transaction.commit();
        session.close();
        sessionFactory.close();
        System.out.println("Saved successfully.");
    }
}
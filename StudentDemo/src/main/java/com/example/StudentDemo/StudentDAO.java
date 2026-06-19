package com.example.StudentDemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StudentDAO {


    private static SessionFactory factory =
            new Configuration().configure().buildSessionFactory();

    private Session getSession() {
        return factory.openSession();
    }

    // Insert
    public void insert(Student p) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.persist(p);

        tx.commit();
        session.close();
    }

    // Find By Id
    public Student findById(int id) {
        Session session = getSession();

        Student product = session.find(Student.class, id);

        session.close();
        return product;
    }

    // Find All
    public List<Student> findAll() {
        Session session = getSession();

        List<Student> products = session
                .createQuery("from Student", Student.class)
                .list();

        session.close();
        return products;
    }

    // Update
    public void update(Student p) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.merge(p);

        tx.commit();
        session.close();
    }

    // Delete
    public void delete(int id) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();

        Student product = session.find(Student.class, id);
        if (product != null) {
            session.remove(product);
        }

        tx.commit();
        session.close();
    }
}

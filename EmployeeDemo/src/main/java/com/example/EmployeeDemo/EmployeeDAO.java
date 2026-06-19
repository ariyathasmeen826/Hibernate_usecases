package com.example.EmployeeDemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeDAO {


    private static SessionFactory factory =
            new Configuration().configure().buildSessionFactory();

    private Session getSession() {
        return factory.openSession();
    }

    // Insert
    public void insert(Employee p) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.persist(p);

        tx.commit();
        session.close();
    }

    // Find By Id
    public Employee findById(int id) {
        Session session = getSession();

        Employee product = session.find(Employee.class, id);

        session.close();
        return product;
    }

    // Find All
    public List<Employee> findAll() {
        Session session = getSession();

        List<Employee> products = session
                .createQuery("from Employee", Employee.class)
                .list();

        session.close();
        return products;
    }

    // Update
    public void update(Employee p) {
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

        Employee product = session.find(Employee.class, id);
        if (product != null) {
            session.remove(product);
        }

        tx.commit();
        session.close();
    }
}

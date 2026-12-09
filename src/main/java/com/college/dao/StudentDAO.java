package com.college.dao;

import com.college.model.Student;
import com.college.util.HibernateUtil;
import com.college.util.PasswordUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class StudentDAO {

    // Register a new student
    public boolean registerStudent(Student student) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            String hashedPassword =
                    PasswordUtil.hashPassword(student.getPassword());

            student.setPassword(hashedPassword);

            session.persist(student);

            tx.commit();

            return true;

        } catch (Exception e) {

            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();
            return false;
        }
    }

    // Student login
    public Student loginStudent(String email, String password) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Student> students = session.createQuery(
                    "FROM Student WHERE email = :email",
                    Student.class)
                    .setParameter("email", email)
                    .getResultList();

            if (!students.isEmpty()) {

                Student student = students.get(0);

                if (PasswordUtil.verifyPassword(
                        password, student.getPassword())) {

                    return student;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Display all students
    public List<Student> getAllStudents() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Student",
                    Student.class)
                    .getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to fetch students", e);
        }
    }
}
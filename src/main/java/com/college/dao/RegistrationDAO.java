package com.college.dao;

import com.college.model.Course;
import com.college.model.Student;
import com.college.model.Registration;
import com.college.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RegistrationDAO {

    // Register a student for a course
    public boolean registerForCourse(int studentId, int courseId) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            // Reduce available seats only if seats are available
            int updated = session.createMutationQuery(
                    "UPDATE Course SET availableSeats = availableSeats - 1 " +
                    "WHERE id = :courseId AND availableSeats > 0")
                    .setParameter("courseId", courseId)
                    .executeUpdate();

            if (updated == 0) {
                tx.rollback();
                return false;
            }

            Student student = session.find(Student.class, studentId);
            Course course = session.find(Course.class, courseId);

            if (student == null || course == null) {
                tx.rollback();
                return false;
            }

            Registration registration = new Registration();

            registration.setStudent(student);
            registration.setCourse(course);

            session.persist(registration);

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

    // Display courses registered by a particular student
    public List<Course> getCoursesByStudentId(int studentId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "SELECT r.course FROM Registration r " +
                    "WHERE r.student.id = :studentId",
                    Course.class)
                    .setParameter("studentId", studentId)
                    .getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Display all registrations
    public List<Registration> getAllRegistrations() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Registration",
                    Registration.class)
                    .getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Course-wise registration report
    public Map<String, Integer> getCourseWiseReport() {

        Map<String, Integer> report = new LinkedHashMap<>();

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Object[]> results = session.createQuery(
                    "SELECT c.name, COUNT(r.id) " +
                    "FROM Course c LEFT JOIN c.registrations r " +
                    "GROUP BY c.id, c.name",
                    Object[].class)
                    .getResultList();

            for (Object[] row : results) {

                String courseName = (String) row[0];
                Long count = (Long) row[1];

                report.put(courseName, count.intValue());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return report;
    }
}
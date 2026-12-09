package com.college.dao;

import com.college.model.Course;
import com.college.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class CourseDAO {

    // Display all courses
    public List<Course> getAllCourses() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Course", Course.class)
                    .getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    // Add a new course
    public boolean addCourse(Course course) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            course.setAvailableSeats(course.getTotalSeats());

            session.persist(course);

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

    // Update course details
    public boolean updateCourse(Course course) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Course existing = session.find(Course.class, course.getId());

            if (existing == null) {
                return false;
            }

            existing.setName(course.getName());
            existing.setInstructor(course.getInstructor());
            existing.setDuration(course.getDuration());
            existing.setTotalSeats(course.getTotalSeats());
            existing.setAvailableSeats(course.getAvailableSeats());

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

    // Delete a course
    public boolean deleteCourse(int courseId) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Course course = session.find(Course.class, courseId);

            if (course == null) {
                return false;
            }

            session.remove(course);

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

    // Search course by ID
    public Course getCourseById(int courseId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.find(Course.class, courseId);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
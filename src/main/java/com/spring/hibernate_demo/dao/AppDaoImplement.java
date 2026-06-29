package com.spring.hibernate_demo.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.spring.hibernate_demo.entity.Course;
import com.spring.hibernate_demo.entity.Instructor;
import com.spring.hibernate_demo.entity.InstructorDetail;
import com.spring.hibernate_demo.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class AppDaoImplement implements AppDao{

	private EntityManager em;
	
	public AppDaoImplement(EntityManager em) {
		this.em = em;
	}
	
	@Override
	@Transactional
	public void save(Instructor theInstructor) {
		em.persist(theInstructor);
		
	}

	@Override
	public Instructor findInstructorById(int theId) {
		return em.find(Instructor.class, theId);
	}
	
	@Override
	@Transactional
	public void deleteInstructorId(int theId) {
		Instructor instructor = em.find(Instructor.class, theId);
		em.remove(instructor);
	}
	
	@Override
	public InstructorDetail findInstructorDetailById(int theId) {
		return em.find(InstructorDetail.class, theId);
	}

	@Override
	public void deleteInstructorDetail(int theId) {
		InstructorDetail instructorDetail = em.find(InstructorDetail.class, theId);
		instructorDetail.getInstructor().setInstructorDeets(null);
		em.remove(instructorDetail);
		
	}

	@Override
	public List<Course> findCoursesByInstructorId(int theId) {
		String q = "FROM Course WHERE instructor.id=:data";
		TypedQuery<Course> query = em.createQuery(q, Course.class);
		query.setParameter("data", theId);
		
		List<Course> courses = query.getResultList();
		return courses;
	}

	@Override
	public Instructor findInstructorByIdJoinFetch(int theId) {
		String q = "SELECT i FROM Instructor i JOIN FETCH i.courses JOIN FETCH i.instructorDeets WHERE i.id=:data";
		TypedQuery<Instructor> query = em.createQuery(q, Instructor.class);
		query.setParameter("data", theId);
		Instructor in = query.getSingleResult();
		return in;
	}

	@Override
	@Transactional
	public void update(Instructor in) {
		em.merge(in);
	}

	@Override
	public void deleteInstructorById(int theId) {
		Instructor in = em.find(Instructor.class, theId);
		List<Course> courses = in.getCourses();
		
		//must remove bcos cascade type
		for(Course c: courses) {
			c.setInstructor(null);
		}
		em.remove(in);
		
	}

	@Override
	@Transactional
	public void save(Course theCourse) {
		em.persist(theCourse);
	}

	@Override
	public Course findCourseAndReviewsByCourseId(int theId) {
		String q = "SELECT c FROM Course c JOIN FETCH c.review WHERE c.id=:data";
		TypedQuery<Course> query = em.createQuery(q, Course.class);		
		query.setParameter("data", theId);
		
		Course course = query.getSingleResult();
		return course;
	}

	@Override
	@Transactional
	public void deleteCourseById(int theId) {
		Course course = em.find(Course.class, theId);
		em.remove(course);
	}

	@Override
	public Course findCourseandStudentByCourseId(int theId) {
		String q = "SELECT c FROM Course c JOIN FETCH c.students WHERE c.id=:data";
		TypedQuery<Course> query = em.createQuery(q, Course.class);
		query.setParameter("data", theId);
		Course course = query.getSingleResult();
		return course;
	}

	@Override
	@Transactional
	public void update(Student student) {
		em.merge(student);
	}

	@Override
	public Student findStudentAndCourseByStudentId(int theId) {
		String q = "SELECT s FROM Student s JOIN FETCH s.courses WHERE s.id=:data";
		TypedQuery<Student> query = em.createQuery(q, Student.class);
		query.setParameter("data", theId);
		Student student = query.getSingleResult();
		
		return student;
	}

	@Override
	@Transactional
	public void deleteStudentById(int theId) {
		Student student = em.find(Student.class, theId);
		
		if(student!= null) {
			List<Course> courses = student.getCourses();
			
			for(Course c: courses) {
				c.getStudents().remove(student);
			}
		}
	}
}

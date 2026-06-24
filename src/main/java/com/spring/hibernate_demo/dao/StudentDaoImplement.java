package com.spring.hibernate_demo.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.spring.hibernate_demo.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class StudentDaoImplement implements StudentDao{

	private EntityManager em;
		
	public StudentDaoImplement(EntityManager em) {
		this.em = em;
    }
		
	@Override
	@Transactional
	public void save(Student theStudent) {
       em.persist(theStudent);
    }

	@Override
	public Student findById(Integer id) {
		return em.find(Student.class, id);
	}

	@Override
	public List<Student> findAll() {
		String q = "FROM Student ORDER BY lastName";
		TypedQuery<Student> query = em.createQuery(q, Student.class);
		return query.getResultList();
		
	}

	@Override
	public List<Student> findByLastName(String lastName) {
		String q = "FROM Student WHERE lastName=:lastName";
		TypedQuery<Student> query = em.createQuery(q, Student.class);
		
		query.setParameter("lastName", lastName);
		return query.getResultList();
	}

	@Override
	@Transactional
	public void update(Student theStudent) {
		em.merge(theStudent);
	}

	@Override
	@Transactional
	public void delete(Integer id) {
		Student student = em.find(Student.class, id);
		
		em.remove(student);
		
	}

	@Override
	@Transactional
	public int deleteAll() {
		int numRows = em.createQuery("DELETE FROM Student").executeUpdate();
		return numRows;
	}
}

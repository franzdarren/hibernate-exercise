package com.spring.hibernate_demo;

import org.springframework.boot.SpringApplication;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.spring.hibernate_demo.dao.StudentDao;
import com.spring.hibernate_demo.entity.Student;

@SpringBootApplication
public class HibernateDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateDemoApplication.class, args);
	}
	
	@Bean
	CommandLineRunner commandLineRunner(StudentDao studentDao) {
		return runner -> {
//			createStudent(studentDao);
//			createStudent(studentDao);
//			createStudent(studentDao);
//			readStudent(studentDao, 1);
//		    queryStudents(studentDao);
//			queryStudentLastName(studentDao, "findme");
//			updateStudent(studentDao, 1, "NEWFIRSTANME", "NEWLAST");
//			deleteStudent(studentDao, 1);
//			deleteAllStudent(studentDao);
		};
	}
	
	private void deleteAllStudent(StudentDao studentDao) {
		int numRowsDeleted = studentDao.deleteAll();
		System.out.println("Successfully deleted " + numRowsDeleted+" rows");
	}

	private void deleteStudent(StudentDao studentDao, int id) {
		studentDao.delete(id);
		System.out.println("Student "+id+" has been deleted.");
	}
	
	private void updateStudent(StudentDao studentDao, int i, String firstName, String lastName) {
		Student student = studentDao.findById(i);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        
        studentDao.update(student);
        
        System.out.println("Updated student: "+student);
		
	}

	private void queryStudentLastName(StudentDao studentDao, String findMe) {
		List<Student> students = studentDao.findByLastName(findMe);
		for (Student student : students) {
			System.out.println("FOUND: "+student);
		}
		
	}

	private void queryStudents(StudentDao studentDao) {
		System.out.println("Finding all students...");
		System.out.println(studentDao.findAll());
	}
	private void readStudent(StudentDao studentDao, int id) {
//		System.out.println("retrieving student id:" + id);
		Student student = studentDao.findById(id);
		System.out.println("found: "+student);
	}

	private void createStudent(StudentDao studentDao) {
		System.out.println("Creating new student object...");
		Student student = new Student(
				"asd", 
				"findme",
				"asd@gmail.com");
		
		System.out.println("saving");
		studentDao.save(student);
		
		System.out.println("Saved. Generated id: " + student.getId());

	}

}

//package com.spring.hibernate_demo;
//
//import org.springframework.boot.SpringApplication;
//
//import java.util.List;
//
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.context.annotation.Bean;
//
//import com.spring.hibernate_demo.dao.StudentDao;
//import com.spring.hibernate_demo.entity.Student;
//
//@SpringBootApplication
//public class HibernateDemoApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(HibernateDemoApplication.class, args);
//	}
//	
//	@Bean("dontrun")
//	CommandLineRunner commandLineRunner(StudentDao studentDao) {
//		return runner -> {
//			createStudent(studentDao);
//			createStudent(studentDao);
//			createStudent(studentDao);
//			readStudent(studentDao, 1);
//			queryStudents(studentDao);
//			queryStudentLastName(studentDao, "findme");
//			updateStudent(studentDao, 1, "NEWFIRSTANME", "NEWLAST");
//			deleteStudent(studentDao, 1);
//			deleteAllStudent(studentDao);
//		};
//	}
//	
//	private void deleteAllStudent(StudentDao studentDao) {
//		try {
//			int numRowsDeleted = studentDao.deleteAll();
//			System.out.println("Successfully deleted " + numRowsDeleted + " rows");
//		} catch (Exception e) {
//			System.err.println("Error deleting all students: " + e.getMessage());
//		}
//	}
//
//	private void deleteStudent(StudentDao studentDao, int id) {
//		try {
//			studentDao.delete(id);
//			System.out.println("Student " + id + " has been deleted.");
//		} catch (Exception e) {
//			System.err.println("Error deleting student with ID " + id + ": " + e.getMessage());
//		}
//	}
//	
//	private void updateStudent(StudentDao studentDao, int i, String firstName, String lastName) {
//		try {
//			Student student = studentDao.findById(i);
//			if (student == null) {
//				System.err.println("Error updating student: Student with ID " + i + " not found.");
//				return;
//			}
//			student.setFirstName(firstName);
//			student.setLastName(lastName);
//			
//			studentDao.update(student);
//			System.out.println("Updated student: " + student);
//		} catch (Exception e) {
//			System.err.println("Error updating student: " + e.getMessage());
//		}
//	}
//
//	private void queryStudentLastName(StudentDao studentDao, String findMe) {
//		try {
//			List<Student> students = studentDao.findByLastName(findMe);
//			for (Student student : students) {
//				System.out.println("FOUND: " + student);
//			}
//		} catch (Exception e) {
//			System.err.println("Error querying student by last name: " + e.getMessage());
//		}
//	}
//
//	private void queryStudents(StudentDao studentDao) {
//		try {
//			System.out.println("Finding all students...");
//			System.out.println(studentDao.findAll());
//		} catch (Exception e) {
//			System.err.println("Error querying all students: " + e.getMessage());
//		}
//	}
//	
//	private void readStudent(StudentDao studentDao, int id) {
//		try {
//			Student student = studentDao.findById(id);
//			if (student == null) {
//				System.err.println("Student with ID " + id + " not found.");
//			} else {
//				System.out.println("found: " + student);
//			}
//		} catch (Exception e) {
//			System.err.println("Error reading student: " + e.getMessage());
//		}
//	}
//
//	private void createStudent(StudentDao studentDao) {
//		try {
//			System.out.println("Creating new student object...");
//			Student student = new Student(
//					"asd", 
//					"findme",
//					"asd@gmail.com");
//			
//			System.out.println("saving");
//			studentDao.save(student);
//			
//			System.out.println("Saved. Generated id: " + student.getId());
//		} catch (Exception e) {
//			System.err.println("Error creating student: " + e.getMessage());
//		}
//	}
//
//}
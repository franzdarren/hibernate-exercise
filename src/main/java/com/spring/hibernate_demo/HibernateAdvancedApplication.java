package com.spring.hibernate_demo;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.spring.hibernate_demo.dao.AppDao;
import com.spring.hibernate_demo.entity.Course;
import com.spring.hibernate_demo.entity.Instructor;
import com.spring.hibernate_demo.entity.InstructorDetail;
import com.spring.hibernate_demo.entity.Review;
import com.spring.hibernate_demo.entity.Student;

@SpringBootApplication
public class HibernateAdvancedApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateAdvancedApplication.class, args);
	}
	
	@Bean
	CommandLineRunner commandLineRunner(AppDao app) {
		return runner -> {
//			createInstructor(app);
//			findInstructor(app, 1);
//			deleteInstructor(app, 1);
//			findInstructorDetail(app, 3);
//			deleteInstructorDetail(app, 3);
//			createInstructorWithCourses(app);
//			findInstructorWithCourses(app, 2);
//			findCoursesForInstructor(app, 2);
//			findInstructorWithCoursesJoinFetch(app, 6);
//			updateInstructor(app, 3, "elnewname","newlastname");
//			createCourseAndReviews(app);
//			retrieveCourseAndReviews(app, 25);
//			deleteCourseAndReviews(app, 25);
//			createCourseAndStudents(app);
//			findCourseAndStudents(app, 30);
//			findStudentAndCourses(app, 24);
//			addMoreCoursesForStudent(app, 20);
//			deleteCoursebyId(app, 28);
			deleteStudent(app, 26);
		};
	}

	private void deleteStudent(AppDao app, int i) {
		System.out.println("deleting student: "+i);
		app.deleteStudentById(i);
		System.out.println("deleted");
	}

	private void deleteCoursebyId(AppDao app, int i) {
		System.out.println("delete: "+i);
		app.deleteCourseById(i);
		
		System.out.println("delete success");
		
		
	}

	private void findStudentAndCourses(AppDao app, int i) {
		Student student = app.findStudentAndCourseByStudentId(i);
		System.out.println("Student: "+student);
		System.out.println("Courses: "+student.getCourses());
		
	}

	private void addMoreCoursesForStudent(AppDao app, int i) {
		Student student = app.findStudentAndCourseByStudentId(i);
		System.out.println("Student: "+student);
		System.out.println("Courses: "+student.getCourses());
		
		Course c1 = new Course("new thing");
		Course c2 = new Course("new cours");
		Course c3 = new Course("new corz");
		
		student.addCourse(c1);
		student.addCourse(c2);
		student.addCourse(c3);
		
		System.out.println("Successfully enrolled");
	}

	private void findCourseAndStudents(AppDao app, int i) {
		Course course = app.findCourseandStudentByCourseId(i);
		
		System.out.println("Course: "+course);
		System.out.println("Students: "+course.getStudents());
	}

	private void createCourseAndStudents(AppDao app) {
		Course course = new Course("atarashii course");
		Student s1 = new Student("john", "microsoft", "jj@gmail.com");
		Student s2 = new Student("john", "bro", "awdwad@gmail.com");
		course.addStudent(s2);
		course.addStudent(s1);
		
		app.save(course);
		System.out.println("enrolled");
		
	}

	private void deleteCourseAndReviews(AppDao app, int i) {
		System.out.println("Delete Course: "+i);
		app.deleteCourseById(i);
		
		System.out.println("deleted");
	}

	private void retrieveCourseAndReviews(AppDao app, int i) {
		System.out.println("course: "+i);
		Course course = app.findCourseAndReviewsByCourseId(i);
		
		System.out.println(course);
		
		System.out.println(course.getReview());
	}

	private void createCourseAndReviews(AppDao app) {
		Course course = new Course("la course");
		
		course.addReview(new Review("ok lang"));
		course.addReview(new Review("pogi"));
		course.addReview(new Review("oke"));
		
		System.out.println("course saved");
		app.save(course);
		
		System.out.println(course);
	}

	private void updateInstructor(AppDao app, int i, String newName, String newLastName) {
		System.out.println("Instructor: "+i);
		Instructor ins = app.findInstructorById(i);
		ins.setFirstName(newName);
		ins.setLastName(newLastName);
		System.out.println("updated: "+ins.toString());
		app.update(ins);
	}

	private void findInstructorWithCoursesJoinFetch(AppDao app, int id) {
		System.out.println("Find instructor id: "+id);
		
		Instructor ins = app.findInstructorByIdJoinFetch(id);
		
		System.out.println("Instructor: "+ins);
		System.out.println("Courses: "+ins.getCourses());
	}

	private void findCoursesForInstructor(AppDao app, int i) {
		System.out.println("Finding instructor id: "+i);
		Instructor ins = app.findInstructorById(i);
		
		System.out.println("Instructor Found: "+ins);
		
		System.out.println("Courses: "+ins.getCourses());
		List<Course> courses = app.findCoursesByInstructorId(i);
		
		ins.setCourses(courses);
		
		System.out.println(ins.getCourses());
	}

	private void findInstructorWithCourses(AppDao app, int i) {
		System.out.println("Finding instructor with courses with id: " + i);
		Instructor ins = app.findInstructorById(i);
		System.out.println("Instructor Found: " + ins);
		System.out.println("Courses: " + ins.getCourses());
		
	}

	private void createInstructorWithCourses(AppDao app) {
		Instructor ins = new Instructor("John",
                "Minecraft",
				"lsls@gmail.com");
		InstructorDetail deets = new InstructorDetail("Gaming", "Playing");
		ins.setInstructorDeets(deets);
		
		Course c1 = new Course("Phys");
		Course c2 = new Course("Bio");
		
		ins.add(c1);
		ins.add(c2);
		
		System.out.println("Instructor Created: "+ins);
		System.out.println("Courses Created: "+ins.getCourses());
		app.save(ins);
	}
	
	private void deleteInstructorDetail(AppDao app, int i) {
		System.out.println("Deleting instructor detail with id: " + i);
		app.deleteInstructorDetail(i);
		System.out.println("Deleted instructor detail with id: " + i);
	}

	private void findInstructorDetail(AppDao app, int i) {
		System.out.println("Finding instructor detail with id: " + i);
		InstructorDetail deets = app.findInstructorDetailById(i);
		System.out.println("Instructor Detail Found: " + deets);
		System.out.println("Instructor: " + deets.getInstructor());
		
	}

	private void deleteInstructor(AppDao app, int i) {
		System.out.println("Deleting instructor with id: " + i);
		int id = 1;
		app.deleteInstructorId(id);
		System.out.println("Deleted instructor with id: " + id);
	}

	private void createInstructor(AppDao app) {
		// create the instructor
		Instructor ins = new Instructor("John",
				"Roblox",
				"asdd@gmail.com");
		InstructorDetail deets = new InstructorDetail("Math", "Solving");
		
		ins.setInstructorDeets(deets);
		
		System.out.println("Instructor Created: "+ins);
		app.save(ins);
	}
	
	private void findInstructor(AppDao app, int id) {
		Instructor ins = app.findInstructorById(id);
		System.out.println("Instructor Found: " + ins);
		System.out.println("Dets: " + ins.getInstructorDeets());
	}

}
package lk.ousl.studentmanagement;

import lk.ousl.studentmanagement.controller.StudentController;
import lk.ousl.studentmanagement.dto.StudentRequest;
import lk.ousl.studentmanagement.model.Student;
import lk.ousl.studentmanagement.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentManagementApplicationTests {

	@Autowired
	private StudentController controller;

	@Autowired
	private StudentRepository repository;

	@BeforeEach
	void clearDatabase() {
		repository.deleteAll();
	}

	private Student createSampleStudent() {
		return controller.createStudent(
				new StudentRequest(
						"Test Student",
						"student@example.com",
						"Software Engineering"));
	}

	@Test
	void contextLoads() {
		assertNotNull(controller);
	}

	@Test
	void testCreateStudent() {
		Student student = createSampleStudent();

		assertNotNull(student.getId());
		assertEquals("Test Student", student.getName());
		assertEquals("student@example.com", student.getEmail());
		assertEquals("Software Engineering", student.getCourse());
	}

	@Test
	void testGetAllStudents() {
		createSampleStudent();

		assertEquals(1, controller.getAllStudents().size());
	}

	@Test
	void testGetStudentById() {
		Student student = createSampleStudent();

		Student result = controller.getStudent(student.getId());

		assertEquals(student.getId(), result.getId());
		assertEquals(student.getName(), result.getName());
	}

	@Test
	void testUpdateStudent() {
		Student student = createSampleStudent();

		Student updated = controller.updateStudent(
				student.getId(),
				new StudentRequest(
						"Updated Student",
						"updated@example.com",
						"Cloud Computing"));

		assertEquals(student.getId(), updated.getId());
		assertEquals("Updated Student", updated.getName());
		assertEquals("updated@example.com", updated.getEmail());
		assertEquals("Cloud Computing", updated.getCourse());
	}

	@Test
	void testDeleteStudent() {
		Student student = createSampleStudent();

		controller.deleteStudent(student.getId());

		assertFalse(repository.existsById(student.getId()));
	}

	@Test
	void testStudentNotFound() {
		ResponseStatusException exception = assertThrows(
				ResponseStatusException.class,
				() -> controller.getStudent(-1L));

		assertEquals(404, exception.getStatusCode().value());
	}

	@Test
	void testEmptyStudentList() {
		assertTrue(controller.getAllStudents().isEmpty());
	}
}
package lk.ousl.studentmanagement.controller;

import lk.ousl.studentmanagement.dto.StudentRequest;
import lk.ousl.studentmanagement.model.Student;
import lk.ousl.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(
            @Valid @RequestBody StudentRequest request) {

        return service.createStudent(toStudent(request));
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequest request) {

        return service.updateStudent(id, toStudent(request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
    }

    private Student toStudent(StudentRequest request) {
        Student student = new Student();

        student.setName(request.name());
        student.setEmail(request.email());
        student.setCourse(request.course());

        return student;
    }
}
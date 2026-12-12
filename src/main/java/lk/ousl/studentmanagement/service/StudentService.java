package lk.ousl.studentmanagement.service;

import lk.ousl.studentmanagement.model.Student;
import lk.ousl.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student createStudent(Student student) {
        student.setId(null);
        return repository.save(student);
    }

    public Student updateStudent(Long id, Student details) {
        Student student = getStudentById(id);

        student.setName(details.getName());
        student.setEmail(details.getEmail());
        student.setCourse(details.getCourse());

        return repository.save(student);
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        repository.delete(student);
    }
}
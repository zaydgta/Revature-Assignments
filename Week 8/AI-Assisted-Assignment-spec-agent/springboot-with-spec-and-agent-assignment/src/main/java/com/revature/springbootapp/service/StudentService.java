package com.revature.springbootapp.service;

import com.revature.springbootapp.model.Student;
import com.revature.springbootapp.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class StudentService {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(Student student) {
        validateStudent(student);

        if (studentRepository.existsByEmailIgnoreCase(student.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.deleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
        }
    }

    private void validateStudent(Student student) {
        if (student == null || student.getName() == null
                || student.getName().length() < 3 || student.getName().length() > 30) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name must contain 3 to 30 characters");
        }

        if (student.getAge() == null || student.getAge() < 18 || student.getAge() > 60) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Age must be between 18 and 60");
        }

        if (student.getEmail() == null || !EMAIL_PATTERN.matcher(student.getEmail()).matches()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A valid email is required");
        }
    }
}

package com.example.studentmanager.service;

import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.StudentRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // get all student
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // get one student from their id
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Student not Found: " + id));
    }

    // addd new stu
    public Student createStudent(Student student) {
        student.setId(null);
        return studentRepository.save(student);

    }

    // update an existing student
    public Student updateStudent(Long id, Student changes) {
        Student existing = getStudentById(id);

        existing.setName(changes.getName());
        existing.setEmail(changes.getEmail());
        existing.setCourse(changes.getCourse());

        return studentRepository.save(existing);
    }

    // Delete Student
    public void deleteStudent(Long id) {
        Student existing = getStudentById(id);
        studentRepository.delete(existing);
    }

}

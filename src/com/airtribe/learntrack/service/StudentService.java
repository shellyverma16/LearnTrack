package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        if (InputValidator.isNullOrEmpty(firstName) || InputValidator.isNullOrEmpty(lastName)) {
            throw new InvalidInputException("First name and last name are required.");
        }
        if (InputValidator.isNullOrEmpty(batch)) {
            throw new InvalidInputException("Batch name cannot be empty.");
        }
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch);
        studentRepository.save(student);
        return student;
    }

    public Student addStudent(String firstName, String lastName, String batch) {
        return addStudent(firstName, lastName, null, batch);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student findById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with ID " + id + " not found."));
    }

    public void updateStudent(int id, String firstName, String lastName, String email) {
        Student student = findById(id);
        if (!InputValidator.isNullOrEmpty(firstName)) student.setFirstName(firstName);
        if (!InputValidator.isNullOrEmpty(lastName)) student.setLastName(lastName);
        if (!InputValidator.isNullOrEmpty(email)) student.setEmail(email);
    }

    public void deactivateStudent(int id) {
        Student student = findById(id);
        if (!student.isActive()) {
            throw new InvalidInputException("Student is already inactive.");
        }
        student.setActive(false);
    }
}

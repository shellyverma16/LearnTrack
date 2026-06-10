package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class EnrollmentService {

    private EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment enroll(Student student, Course course) {
        if (!student.isActive()) {
            throw new InvalidInputException("Cannot enroll an inactive student.");
        }
        if (!course.isActive()) {
            throw new InvalidInputException("Cannot enroll in an inactive course.");
        }
        for (Enrollment e : enrollmentRepository.findAll()) {
            if (e.getStudentId() == student.getId()
                    && e.getCourseId() == course.getId()
                    && e.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new InvalidInputException("Student is already enrolled in this course.");
            }
        }
        Enrollment enrollment = new Enrollment(IdGenerator.getNextEnrollmentId(), student.getId(), course.getId());
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsForStudent(int studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public Enrollment findById(int id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Enrollment with ID " + id + " not found."));
    }

    public void markCompleted(int enrollmentId) {
        findById(enrollmentId).setStatus(EnrollmentStatus.COMPLETED);
    }

    public void cancelEnrollment(int enrollmentId) {
        findById(enrollmentId).setStatus(EnrollmentStatus.CANCELLED);
    }
}

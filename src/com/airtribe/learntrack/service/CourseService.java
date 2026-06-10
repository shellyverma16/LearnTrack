package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class CourseService {

    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        if (InputValidator.isNullOrEmpty(courseName)) {
            throw new InvalidInputException("Course name cannot be empty.");
        }
        if (!InputValidator.isPositiveNumber(durationInWeeks)) {
            throw new InvalidInputException("Duration must be at least 1 week.");
        }
        Course course = new Course(IdGenerator.getNextCourseId(), courseName, description, durationInWeeks);
        courseRepository.save(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course findById(int id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Course with ID " + id + " not found."));
    }

    public void activateCourse(int id) {
        findById(id).setStatus(CourseStatus.ACTIVE);
    }

    public void deactivateCourse(int id) {
        findById(id).setStatus(CourseStatus.INACTIVE);
    }
}

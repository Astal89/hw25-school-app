package ru.hogwarts.school.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.exception.StudentNotFoundException;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.*;

@Service
public class StudentService {
    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
        logger.info("Was invoked method for create student");
        if (student == null) {
            logger.error("Student creation failed: student must not be null");
            throw new IllegalArgumentException("Значение Student не должно быть NULL");
        }
        return studentRepository.save(student);
    }

    public Student findStudent(long id) {
        logger.info("Was invoked method for find student by id[{}]", id);
        return studentRepository.findById(id)
                .orElseThrow(() ->
                {
                    logger.warn("Student not found by id [{}]", id);
                    return new StudentNotFoundException(id);
                });
    }

    public Student editStudent(Student student) {
        logger.info("Was invoked method for edit student");
        if (student == null) {
            logger.error("Student editing failed: student must not be null");
            throw new IllegalArgumentException("Значение Student не должно быть NULL");
        }
        return studentRepository.save(student);
    }

    public void deleteStudent(long id) {
        logger.info("Was invoked method for delete student by id[{}]", id);
        studentRepository.deleteById(id);
    }

    public Collection<Student> getAllStudents() {
        logger.info("Was invoked method for get all students");
        return studentRepository.findAll();
    }

    public Collection<Student> getStudentsByAge(int age) {
        logger.info("Was invoked method for getStudents by age[{}]", age);
        return studentRepository.findByAge(age);
    }

    public Collection<Student> getStudentsByAgeBetween(int min, int max) {
        logger.info("Was invoked method for getStudents by age between [{}] and [{}]", min, max);
        return studentRepository.findByAgeBetween(min, max);
    }

    public Faculty getFaculty(Long id) {
        logger.info("Was invoked method for get student faculty");
        Student student = findStudent(id);
        return student.getFaculty();
    }

    public Integer getStudentsAmount() {
        logger.info("Was invoked method for get students amount");
        return studentRepository.getStudentsAmount();
    }

    public Double getAverageAge() {
        logger.info("Was invoked method for get students average age");
        return studentRepository.getAverageAge().orElse(0.0d);
    }

    public Collection<Student> findLastFive() {
        logger.info("Was invoked method for find last five students");
        return studentRepository.findLasFive();
    }

}

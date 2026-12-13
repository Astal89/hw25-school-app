package ru.hogwarts.school.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.controller.FacultyController;
import ru.hogwarts.school.exception.FacultyNotFoundException;
import ru.hogwarts.school.exception.StudentNotFoundException;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.FacultyRepository;

import java.util.*;

@Service
public class FacultyService {
    private static final Logger logger = LoggerFactory.getLogger(FacultyService.class);
    private final FacultyRepository facultyRepository;

    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    public Faculty createFaculty(Faculty faculty) {
        logger.info("Was invoked method for create faculty");
        if (faculty == null) {
            logger.error("Faculty creation failed: faculty must not be null");
            throw new IllegalArgumentException("Значение Faculty не должно быть NULL");
        }
        return facultyRepository.save(faculty);
    }

    public Faculty findFaculty(long id) {
        logger.info("Was invoked method for find faculty by id[{}]", id);
        return facultyRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Faculty not found by id[{}]", id);
                    return new FacultyNotFoundException(id);
                });
    }

    public Faculty editFaculty(Faculty faculty) {
        logger.info("Was invoked method for edit faculty");
        if (faculty == null) {
            logger.error("Faculty editing failed: faculty must not be null");
            throw new IllegalArgumentException("Значение Faculty не должно быть NULL");
        }
       return facultyRepository.save(faculty);
    }

    public void deleteFaculty(long id) {
        logger.info("Was invoked method for delete faculty by id [{}]", id);
        facultyRepository.deleteById(id);
    }

    public Collection<Faculty> getAllFaculties() {
        logger.info("Was invoked method for get all faculties");
        return facultyRepository.findAll();
    }

    public Collection<Faculty> getFacultiesByColor(String color) {
        logger.info("Was invoked method for get faculty by color [{}]", color);
        return facultyRepository.findByColor(color);
    }

    public Collection<Faculty> getFacultiesByNameOrColorIgnoreCase(String name, String color) {
        logger.info("Was invoked method for get faculty by name [{}] or color [{}]", name, color);
        return facultyRepository.findByNameIgnoreCaseOrColorIgnoreCase(name, color);
    }

    public Collection<Student> getStudents(Long id) {
        logger.info("Was invoked method for get students by faculty id [{}]", id);
        Faculty faculty = findFaculty(id);
        return faculty.getStudents();
    }

}

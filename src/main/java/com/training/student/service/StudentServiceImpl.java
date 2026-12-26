package com.training.student.service;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentServiceImpl.class);

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void addStudent(Student student) {

        logger.info("Adding student: {}", student.getName());

        repository.save(student);

        logger.info("Student added successfully with ID: {}",
                student.getId());
    }

    @Override
    public List<Student> getAllStudents() {

        logger.info("Fetching all students");

        return repository.findAll();
    }

    @Override
    public Student getStudentById(int id) {

        logger.info("Searching for student with ID: {}", id);

        return repository.findById(id);
    }

    @Override
    public boolean updateStudent(Student student) {

        logger.info("Updating student with ID: {}", student.getId());

        boolean updated = repository.update(student);

        if (updated) {
            logger.info("Student updated successfully");
        } else {
            logger.warn("Student not found for update");
        }

        return updated;
    }

    @Override
public List<Student> getStudentsByPage(int page, int pageSize) {

    logger.info("Fetching students: page={}, size={}", page, pageSize);

    return repository.findAllPaginated(page, pageSize);
}

@Override
public int getTotalStudents() {

    return repository.countStudents();
}
    @Override
public List<Student> searchStudentsByName(String name) {

    logger.info("Searching students by name: {}", name);

    return repository.findByName(name);
}

@Override
public int getGmailStudentCount() {

    logger.info("Counting students with Gmail addresses");

    return repository.countGmailStudents();
}

@Override
public int getOtherEmailStudentCount() {

    logger.info("Counting students with other email providers");

    return repository.countOtherEmailStudents();
}

@Override
public boolean isEmailRegistered(String email) {

    logger.info("Checking whether email is already registered");

    return repository.existsByEmail(email);
}

    @Override
    public boolean deleteStudent(int id) {

        logger.info("Deleting student with ID: {}", id);

        boolean deleted = repository.deleteById(id);

        if (deleted) {
            logger.info("Student deleted successfully");
        } else {
            logger.warn("Student not found for deletion");
        }

        return deleted;
    }
}
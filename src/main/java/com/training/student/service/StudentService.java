package com.training.student.service;

import com.training.student.model.Student;
import java.util.List;

public interface StudentService {

    void addStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(int id);

    boolean updateStudent(Student student);

    boolean deleteStudent(int id);

    List<Student> searchStudentsByName(String name);

    List<Student> getStudentsByPage(int page, int pageSize);

int getTotalStudents();

int getGmailStudentCount();

int getOtherEmailStudentCount();
boolean isEmailRegistered(String email);

}
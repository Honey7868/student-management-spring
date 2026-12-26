package com.training.student;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;

import java.util.List;
import java.util.Scanner;
import java.util.Comparator;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.BufferedReader;
import org.springframework.dao.DuplicateKeyException;

public class StudentManagementApplication {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class);
             Scanner scanner = new Scanner(System.in)) {

            StudentService service = context.getBean(StudentService.class);

            boolean running = true;

            while (running) {

                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student by ID");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Search Student by Name");
System.out.println("7. Sort Students");
System.out.println("8. View Students with Pagination");
System.out.println("9. Student Statistics");
System.out.println("10. Export Students to CSV");
System.out.println("11. Import Students from CSV");
System.out.println("12. Exit");
                System.out.print("Enter your choice: ");

                String input = scanner.nextLine();

                int choice;

                try {
                    choice = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid choice! Enter a number.");
                    continue;
                }

                try {

                    switch (choice) {

                        case 1:
                            String name = readValidName(scanner);
                            String email = readValidEmail(scanner);

                            Student newStudent = new Student();
                            newStudent.setName(name);
                            newStudent.setEmail(email);

                           if (service.isEmailRegistered(newStudent.getEmail())) {
    System.out.println("This email is already registered!");
    break;
}

service.addStudent(newStudent);

                            System.out.println(
                                    "Student added successfully! ID: "
                                            + newStudent.getId()
                            );
                            break;

                        case 2:
                            List<Student> students = service.getAllStudents();

                            if (students.isEmpty()) {
                                System.out.println("No students found.");
                            } else {
                                System.out.println("\n--- Student List ---");

                                for (Student student : students) {
                                    System.out.println(
                                            student.getId() + " | "
                                                    + student.getName() + " | "
                                                    + student.getEmail()
                                    );
                                }
                            }
                            break;

                        case 3:
                            int searchId = readValidId(scanner);

                            Student found = service.getStudentById(searchId);

                            if (found != null) {
                                System.out.println(
                                        found.getId() + " | "
                                                + found.getName() + " | "
                                                + found.getEmail()
                                );
                            } else {
                                System.out.println("Student not found.");
                            }
                            break;

                        case 4:
                            int updateId = readValidId(scanner);

                            Student existing = service.getStudentById(updateId);

                            if (existing == null) {
                                System.out.println("Student not found.");
                                break;
                            }

                            System.out.println("Enter updated student details:");

                            existing.setName(readValidName(scanner));
                            existing.setEmail(readValidEmail(scanner));

                            boolean updated = service.updateStudent(existing);

                            System.out.println(
                                    updated
                                            ? "Student updated successfully!"
                                            : "Update failed."
                            );
                            break;

                        case 5:
                            int deleteId = readValidId(scanner);

                            boolean deleted = service.deleteStudent(deleteId);

                            System.out.println(
                                    deleted
                                            ? "Student deleted successfully!"
                                            : "Student not found."
                            );
                            break;

                        case 6:
    System.out.print("Enter student name to search: ");
    String searchName = scanner.nextLine().trim();

    if (searchName.isEmpty()) {
        System.out.println("Search name cannot be empty.");
        break;
    }

    List<Student> results = service.searchStudentsByName(searchName);

    if (results.isEmpty()) {
        System.out.println("No students found with that name.");
    } else {
        System.out.println("\n--- Search Results ---");

        for (Student student : results) {
            System.out.println(
                    student.getId() + " | "
                    + student.getName() + " | "
                    + student.getEmail()
            );
        }
    }
    break;

case 7:

    List<Student> sortedStudents = service.getAllStudents();

    if (sortedStudents.isEmpty()) {
        System.out.println("No students available to sort.");
        break;
    }

    System.out.println("\n--- Sort Students ---");
    System.out.println("1. Sort by ID (Ascending)");
    System.out.println("2. Sort by ID (Descending)");
    System.out.println("3. Sort by Name (A-Z)");
    System.out.println("4. Sort by Name (Z-A)");
    System.out.print("Enter sorting choice: ");

    int sortChoice;

    try {
        sortChoice = Integer.parseInt(scanner.nextLine());
    } catch (NumberFormatException e) {
        System.out.println("Invalid sorting choice.");
        break;
    }

    switch (sortChoice) {

        case 1:
            sortedStudents.sort(
                Comparator.comparingInt(Student::getId)
            );
            break;

        case 2:
            sortedStudents.sort(
                Comparator.comparingInt(Student::getId).reversed()
            );
            break;

        case 3:
            sortedStudents.sort(
                Comparator.comparing(
                    Student::getName,
                    String.CASE_INSENSITIVE_ORDER
                )
            );
            break;

        case 4:
            sortedStudents.sort(
                Comparator.comparing(
                    Student::getName,
                    String.CASE_INSENSITIVE_ORDER
                ).reversed()
            );
            break;

        default:
            System.out.println("Invalid sorting choice.");
            break;
    }

    if (sortChoice < 1 || sortChoice > 4) {
        break;
    }

    System.out.println("\n--- Sorted Students ---");

    for (Student student : sortedStudents) {
        System.out.println(
            student.getId() + " | "
            + student.getName() + " | "
            + student.getEmail()
        );
    }

    break;

case 8:

    int pageSize = 5;

    int totalStudents = service.getTotalStudents();

    if (totalStudents == 0) {
        System.out.println("No students found.");
        break;
    }

    int totalPages = (int) Math.ceil(
            (double) totalStudents / pageSize
    );

    int currentPage = 1;

    while (true) {

        List<Student> pageStudents =
                service.getStudentsByPage(currentPage, pageSize);

        System.out.println(
                "\n--- Page " + currentPage + " of " + totalPages + " ---"
        );

        for (Student student : pageStudents) {
            System.out.println(
                    student.getId() + " | "
                    + student.getName() + " | "
                    + student.getEmail()
            );
        }

        System.out.println("\nN - Next Page");
        System.out.println("P - Previous Page");
        System.out.println("Q - Back to Main Menu");
        System.out.print("Enter choice: ");

        String pageChoice = scanner.nextLine().trim().toUpperCase();

        if (pageChoice.equals("N")) {

            if (currentPage < totalPages) {
                currentPage++;
            } else {
                System.out.println("You are on the last page.");
            }

        } else if (pageChoice.equals("P")) {

            if (currentPage > 1) {
                currentPage--;
            } else {
                System.out.println("You are on the first page.");
            }

        } else if (pageChoice.equals("Q")) {

            break;

        } else {

            System.out.println("Invalid choice.");
        }
    }

    break;

case 9:

    int total = service.getTotalStudents();
    int gmailCount = service.getGmailStudentCount();
    int otherCount = service.getOtherEmailStudentCount();

    System.out.println("\n===== STUDENT STATISTICS =====");

    System.out.println("Total Students: " + total);

    System.out.println("Gmail Students: " + gmailCount);

    System.out.println("Other Email Students: " + otherCount);

    break;

case 10:

    List<Student> exportStudents = service.getAllStudents();

    if (exportStudents.isEmpty()) {
        System.out.println("No students available to export.");
        break;
    }

    String fileName = "students.csv";

    try (BufferedWriter writer =
                 Files.newBufferedWriter(Paths.get(fileName))) {

        // CSV header
        writer.write("ID,Name,Email");
        writer.newLine();

        // Write student records
        for (Student student : exportStudents) {

            writer.write(
                    student.getId() + ","
                    + student.getName() + ","
                    + student.getEmail()
            );

            writer.newLine();
        }

        System.out.println(
                "Students exported successfully to " + fileName
        );

    } catch (IOException e) {

        System.out.println("Error exporting students.");

        System.err.println(e.getMessage());
    }

    break;

case 11:

    String importFile = "students_import.csv";

    int importedCount = 0;
    int skippedCount = 0;

    try (BufferedReader reader =
                 Files.newBufferedReader(Paths.get(importFile))) {

        String line;

        // Skip the CSV header
        reader.readLine();

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",", -1);

            if (data.length != 2) {
                skippedCount++;
                continue;
            }

            String importName = data[0].trim();
            String importEmail = data[1].trim();

            if (importName.isEmpty()
                    || importName.length() > 100
                    || !importEmail.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
                    )
                    || importEmail.length() > 150) {

                skippedCount++;
                continue;
            }

            Student importedStudent = new Student();
            importedStudent.setName(importName);
            importedStudent.setEmail(importEmail);

           try {

    if (service.isEmailRegistered(importEmail)) {
        skippedCount++;
        System.out.println(
                "Duplicate email skipped: " + importEmail
        );
        continue;
    }

    service.addStudent(importedStudent);
    importedCount++;

} catch (DuplicateKeyException e) {

    skippedCount++;
    System.out.println(
            "Duplicate email skipped: " + importEmail
    );

} catch (DataAccessException e) {

    skippedCount++;
    System.out.println(
            "Database error while importing: " + importName
    );
}
        }
        System.out.println("\nCSV Import Completed!");
        System.out.println("Students imported: " + importedCount);
        System.out.println("Records skipped: " + skippedCount);

    } catch (IOException e) {

        System.out.println("Error reading CSV file.");
        System.err.println(e.getMessage());
    }

    break;

case 12:
    running = false;
    System.out.println("Exiting Student Management System.");
    break;

                        default:
                            System.out.println("Invalid choice! Try again.");
                    }

                } catch (DuplicateKeyException e) {

    System.out.println(
            "This email address is already registered!"
    );

} catch (DataAccessException e) {

    System.out.println(
            "Database operation failed. Please try again."
    );

    System.err.println("Error: " + e.getMessage());
}
            }
        }
    }

    // Validate student name
    private static String readValidName(Scanner scanner) {

        while (true) {

            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();

            if (!name.isEmpty() && name.length() <= 100) {
                return name;
            }

            System.out.println(
                    "Invalid name! Name must contain 1 to 100 characters."
            );
        }
    }

    // Validate email address
    private static String readValidEmail(Scanner scanner) {

        while (true) {

            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();

            if (email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            ) && email.length() <= 150) {

                return email;
            }

            System.out.println("Invalid email! Try again.");
        }
    }

    // Validate student ID
    private static int readValidId(Scanner scanner) {

        while (true) {

            System.out.print("Enter student ID: ");

            try {

                int id = Integer.parseInt(scanner.nextLine());

                if (id > 0) {
                    return id;
                }

                System.out.println("Student ID must be positive.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid ID! Enter a number.");
            }
        }
    }
}
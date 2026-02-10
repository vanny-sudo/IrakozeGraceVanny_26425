package com.student.controller;

import com.student.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Student Registration Management
 * Handles all student-related API endpoints
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    // In-memory storage for students
    private List<Student> students = new ArrayList<>();
    private Long nextId = 1L;

    // Constructor - Initialize with sample data (5 students with different majors and GPAs)
    public StudentController() {
        students.add(new Student(nextId++, "John", "Doe", "john.doe@example.com", "Computer Science", 3.8));
        students.add(new Student(nextId++, "Jane", "Smith", "jane.smith@example.com", "Computer Science", 3.9));
        students.add(new Student(nextId++, "Mike", "Johnson", "mike.j@example.com", "Business Administration", 3.2));
        students.add(new Student(nextId++, "Sarah", "Williams", "sarah.w@example.com", "Engineering", 3.6));
        students.add(new Student(nextId++, "David", "Brown", "david.b@example.com", "Computer Science", 3.4));
    }

    /**
     * GET /api/students - Get all students
     * @return List of all students
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(students);
    }

    /**
     * GET /api/students/{studentId} - Get student by ID
     * @param studentId Student ID
     * @return Student object or 404 if not found
     */
    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
        Optional<Student> student = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst();
        
        return student.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/students/major/{major} - Get all students by major
     * @param major Major to filter by
     * @return List of students with the specified major
     */
    @GetMapping("/major/{major}")
    public ResponseEntity<List<Student>> getStudentsByMajor(@PathVariable String major) {
        List<Student> filteredStudents = students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .toList();
        
        return ResponseEntity.ok(filteredStudents);
    }

    /**
     * GET /api/students/filter?gpa={minGpa} - Filter students with GPA >= minimum
     * @param gpa Minimum GPA threshold
     * @return List of students with GPA greater than or equal to the minimum
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Student>> filterStudentsByGpa(@RequestParam Double gpa) {
        List<Student> filteredStudents = students.stream()
                .filter(s -> s.getGpa() >= gpa)
                .toList();
        
        return ResponseEntity.ok(filteredStudents);
    }

    /**
     * POST /api/students - Register a new student
     * @param student Student object from request body
     * @return Created student with 201 status
     */
    @PostMapping
    public ResponseEntity<Student> registerStudent(@RequestBody Student student) {
        student.setStudentId(nextId++);
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    /**
     * PUT /api/students/{studentId} - Update student information
     * @param studentId Student ID to update
     * @param updatedStudent Updated student information
     * @return Updated student or 404 if not found
     */
    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long studentId, 
                                                 @RequestBody Student updatedStudent) {
        Optional<Student> existingStudent = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst();
        
        if (existingStudent.isPresent()) {
            Student student = existingStudent.get();
            student.setFirstName(updatedStudent.getFirstName());
            student.setLastName(updatedStudent.getLastName());
            student.setEmail(updatedStudent.getEmail());
            student.setMajor(updatedStudent.getMajor());
            student.setGpa(updatedStudent.getGpa());
            return ResponseEntity.ok(student);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

package com.studentmanagement;

import java.util.*;

/**
 * StudentDatabase Class
 * Manages all student records using ArrayList
 */
public class StudentDatabase {
    private ArrayList<Student> students;
    private int nextId;

    public StudentDatabase() {
        students = new ArrayList<>();
        nextId = 1;
        // Add some sample data
        addSampleData();
    }

    // Add sample students
    private void addSampleData() {
        addStudent(new Student(nextId++, "Rahul Sharma", "rahul@email.com", "Computer Science", 8.5));
        addStudent(new Student(nextId++, "Priya Patel", "priya@email.com", "Information Technology", 9.0));
        addStudent(new Student(nextId++, "Amit Kumar", "amit@email.com", "Electronics", 7.8));
    }

    // Add a new student
    public void addStudent(Student student) {
        students.add(student);
    }

    // Create and add a new student
    public Student addStudent(String name, String email, String course, double gpa) {
        Student student = new Student(nextId++, name, email, course, gpa);
        students.add(student);
        return student;
    }

    // Get all students
    public ArrayList<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    // Search student by ID
    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    // Search students by name (partial match)
    public ArrayList<Student> searchByName(String name) {
        ArrayList<Student> results = new ArrayList<>();
        String searchTerm = name.toLowerCase();
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(searchTerm)) {
                results.add(student);
            }
        }
        return results;
    }

    // Update student
    public boolean updateStudent(int id, String name, String email, String course, double gpa) {
        Student student = findStudentById(id);
        if (student != null) {
            student.setName(name);
            student.setEmail(email);
            student.setCourse(course);
            student.setGpa(gpa);
            return true;
        }
        return false;
    }

    // Delete student
    public boolean deleteStudent(int id) {
        Student student = findStudentById(id);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    // Get statistics
    public double getAverageGPA() {
        if (students.isEmpty()) return 0.0;
        double sum = 0;
        for (Student student : students) {
            sum += student.getGpa();
        }
        return sum / students.size();
    }

    public int getTotalStudents() {
        return students.size();
    }

    // Get top performers
    public ArrayList<Student> getTopPerformers(int count) {
        ArrayList<Student> sorted = new ArrayList<>(students);
        sorted.sort((s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa()));
        return new ArrayList<>(sorted.subList(0, Math.min(count, sorted.size())));
    }
}

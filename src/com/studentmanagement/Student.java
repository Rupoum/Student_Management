package com.studentmanagement;

/**
 * Student Model Class
 * Represents a student with basic information
 */
public class Student {
    private int id;
    private String name;
    private String email;
    private String course;
    private double gpa;

    // Constructor
    public Student(int id, String name, String email, String course, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.gpa = gpa;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public double getGpa() {
        return gpa;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Email: %s | Course: %s | GPA: %.2f",
                id, name, email, course, gpa);
    }
}

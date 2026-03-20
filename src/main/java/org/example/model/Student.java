package org.example.model;

public class Student {
    private int studentId;
    private String name;
    private String course;
    private double marks;

    public Student(int studentId, String name, String course, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // Getters
    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public double getMarks() { return marks; }

    @Override
    public String toString() {
        return String.format("ID: %d : Name: %-10s : Course: %-10s : Marks: %.2f",
                studentId, name, course, marks);
    }
}
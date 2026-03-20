package org.example.service;

import org.example.model.Student;
import org.example.exception.StudentException;

import java.util.*;
import java.util.stream.Collectors;

public class StudentManager {

    private Map<Integer, Student> studentMap = new HashMap<>();
    public void addStudent(Student s) throws StudentException {

        boolean exists = studentMap.values().stream()
                .anyMatch(student -> student.getStudentId() == s.getStudentId());

        if (exists) {
            throw new StudentException("Error: Student ID " + s.getStudentId() + " already exists!");
        }
        studentMap.put(s.getStudentId(), s);
        System.out.println("Student added successfully!");
    }

    public List<Student> getAll() {
        return new ArrayList<>(studentMap.values());
    }

    public List<Student> getHighScorers() {
        return studentMap.values().stream()
                .filter(s -> s.getMarks() > 70)
                .collect(Collectors.toList());
    }

    public void groupByCourse() {
        Map<String, List<Student>> grouped = studentMap.values().stream()
                .collect(Collectors.groupingBy(Student::getCourse));

        grouped.forEach((course, list) -> {
            System.out.println("\nCourse: " + course);
            list.forEach(System.out::println);
        });
    }

    public List<Student> sortByMarks() {
        List<Student> sortedList = new ArrayList<>(studentMap.values());
        sortedList.sort((s1, s2) -> Double.compare(s2.getMarks(), s1.getMarks()));
        return sortedList;
    }
}
package com.example.studentapp.service;

import com.example.studentapp.model.Student;
import com.example.studentapp.exception.StudentNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {

    private static Map<Integer, Student> studentDB = new HashMap<>();

    static {
        studentDB.put(1, new Student(1, "Divisha", "CSE"));
        studentDB.put(2, new Student(2, "Rahul", "IT"));
    }

    public Student getStudentById(int id) {
        if (!studentDB.containsKey(id)) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }
        return studentDB.get(id);
    }
}
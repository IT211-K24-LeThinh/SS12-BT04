package com.re.ss12.service;

import com.re.ss12.exception.StudentNotFoundException;
import com.re.ss12.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private static final Logger log = LoggerFactory.getLogger(StudentService.class);
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public StudentService() {
        students.add(new Student(idCounter.getAndIncrement(), "SV001", "Nguyen Van A", "CNTT", 3.5));
        students.add(new Student(idCounter.getAndIncrement(), "SV002", "Tran Thi B", "Kinh te", 3.8));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("StudentNotFoundException: id={}", id);
                    return new StudentNotFoundException(id);
                });
    }

    public Student addStudent(Student student) {
        student.setId(idCounter.getAndIncrement());
        students.add(student);
        return student;
    }

    public Student updateStudent(Long id, Student updated) {
        Student existing = getStudentById(id);
        existing.setStudentCode(updated.getStudentCode());
        existing.setFullName(updated.getFullName());
        existing.setMajor(updated.getMajor());
        existing.setGpa(updated.getGpa());
        return existing;
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        students.remove(student);
    }
}

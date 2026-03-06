package com.example.student.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.student.entity.ClassEntity;
import com.example.student.entity.Enrollment;
import com.example.student.entity.Student;
import com.example.student.repository.ClassRepository;
import com.example.student.repository.EnrollmentRepository;
import com.example.student.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepo;
    private final ClassRepository classRepo;
    private final StudentRepository studentRepo;

    @Transactional
    public Enrollment enroll(Long studentId, Long classId) {

        ClassEntity clazz = classRepo.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class not found"));

        if (enrollmentRepo.countByClazzId(classId) >= clazz.getCapacity()) {
            throw new RuntimeException("Class is full");
        }

        if (enrollmentRepo.existsByStudentIdAndClazzId(studentId, classId)) {
            throw new RuntimeException("Already enrolled");
        }

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setClazz(clazz);
        enrollment.setEnrolledAt(LocalDateTime.now());

        return enrollmentRepo.save(enrollment);
    }
}
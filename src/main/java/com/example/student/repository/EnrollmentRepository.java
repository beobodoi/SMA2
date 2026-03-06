package com.example.student.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.student.entity.ClassEntity;
import com.example.student.entity.Enrollment;
import com.example.student.entity.Student;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    long countByClazzId(Long classId);

    boolean existsByStudentIdAndClazzId(Long studentId, Long classId);

    @Query("SELECT e.student FROM Enrollment e WHERE e.clazz.id = :classId")
    List<Student> findStudentsByClassId(@Param("classId") Long classId);

    @Query("SELECT e.clazz FROM Enrollment e WHERE e.student.id = :studentId")
    List<ClassEntity> findClassesByStudentId(@Param("studentId") Long studentId);
}
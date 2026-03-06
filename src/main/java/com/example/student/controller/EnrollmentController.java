package com.example.student.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.dto.EnrollmentRequest;
import com.example.student.entity.Enrollment;
import com.example.student.service.EnrollmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    @PostMapping
    public Enrollment enroll(@Valid @RequestBody EnrollmentRequest req){
        return service.enroll(req.getStudentId(), req.getClassId());
    }
}
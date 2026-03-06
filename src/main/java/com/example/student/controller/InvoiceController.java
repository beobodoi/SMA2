package com.example.student.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.dto.PaymentRequest;
import com.example.student.entity.Invoice;
import com.example.student.service.InvoiceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/invoices")
public class InvoiceController {

    private final InvoiceService service;

    @PostMapping("/{id}/pay")
    public Invoice pay(@PathVariable Long id,
                       @Valid @RequestBody PaymentRequest req){
        return service.pay(id, req);
    }
}
package com.example.student.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.student.dto.PaymentRequest;
import com.example.student.entity.Invoice;
import com.example.student.entity.InvoiceStatus;
import com.example.student.entity.Payment;
import com.example.student.repository.InvoiceRepository;
import com.example.student.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepo;
    private final PaymentRepository paymentRepo;

    @Transactional
    public Invoice pay(Long invoiceId, PaymentRequest req){

        Invoice invoice = invoiceRepo.findByIdForUpdate(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new RuntimeException("Invoice already paid");
        }

        if (invoice.getStatus() == InvoiceStatus.CANCELED) {
            throw new RuntimeException("Invoice canceled");
        }

        BigDecimal newAmount =
                invoice.getAmountPaid().add(req.getAmount());

        
        if (newAmount.compareTo(invoice.getAmountTotal()) > 0) {
            throw new RuntimeException("Overpayment not allowed");
        }

        
        Payment payment = new Payment();
        payment.setInvoice(invoice);
        payment.setAmount(req.getAmount());
        payment.setMethod(req.getMethod());
        payment.setPaidAt(LocalDateTime.now());
        payment.setCreatedAt(LocalDateTime.now());

        paymentRepo.save(payment);

        
        invoice.setAmountPaid(newAmount);

        if (newAmount.compareTo(invoice.getAmountTotal()) == 0) {
            invoice.setStatus(InvoiceStatus.PAID);
        } else {
            invoice.setStatus(InvoiceStatus.PARTIALLY_PAID);
        }

        return invoice;
    }
}
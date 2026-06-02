package com.example.bai3.service;

import com.example.bai3.annotation.RequireManagerApproval;
import com.example.bai3.annotation.RequireOtp;
import com.example.bai3.entity.Transaction;
import com.example.bai3.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final TransactionRepository transactionRepository;

    public Transaction processDomesticPayment(Double amount, String currency) {
        Transaction transaction = Transaction.builder()
                .transactionCode("DOM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .amount(amount)
                .currency(currency)
                .type("DOMESTIC")
                .build();
        return transactionRepository.save(transaction);
    }

    @RequireOtp
    public Transaction processInternationalPayment(Double amount, String currency) {
        Transaction transaction = Transaction.builder()
                .transactionCode("INT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .amount(amount)
                .currency(currency)
                .type("INTERNATIONAL")
                .build();
        return transactionRepository.save(transaction);
    }

    @RequireManagerApproval
    public Transaction processRefund(String transactionCode, Double amount) {
        Transaction transaction = Transaction.builder()
                .transactionCode("REF-" + transactionCode)
                .amount(amount)
                .currency("VND") // Default for simplicity, normally should match original tx
                .type("REFUND")
                .build();
        return transactionRepository.save(transaction);
    }
}

package com.pajak.taxmanagement.controller;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pajak.taxmanagement.model.TaxTransaction;
import com.pajak.taxmanagement.repository.TaxTransactionRepository;
import com.pajak.taxmanagement.service.TaxService;

@RestController
@RequestMapping("/api/tax")
@CrossOrigin(origins = "*")
public class TaxController {

    @Autowired
    private TaxService taxService;

    @Autowired
    private TaxTransactionRepository transactionRepository;

    @GetMapping("/all")
    public List<TaxTransaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @PostMapping("/onboarding-complete/{userId}")
    public ResponseEntity<?> completeOnboarding(@PathVariable Long userId) {
        try {
            taxService.completeOnboarding(userId);
            return ResponseEntity.ok(Collections.singletonMap("status", "success"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Collections.singletonMap("error", e.getMessage()));
        }
    }

    @PostMapping("/calculate")
    public ResponseEntity<?> calculate(@RequestBody Map<String, Object> payload) {
        try {
            // Konversi manual untuk menghindari error tipe data
            Long userId = Long.valueOf(payload.get("userId").toString());
            Long categoryId = Long.valueOf(payload.get("categoryId").toString());
            Double amount = Double.valueOf(payload.get("amount").toString());

            taxService.processTaxCalculation(userId, categoryId, amount);
            return ResponseEntity.ok(Collections.singletonMap("status", "success"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", "Gagal menyimpan data: " + e.getMessage()));
        }
    }
}
package com.pajak.taxmanagement.controller;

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

import com.pajak.taxmanagement.model.TaxQuestion;
import com.pajak.taxmanagement.model.TaxTransaction;
import com.pajak.taxmanagement.repository.TaxTransactionRepository;
import com.pajak.taxmanagement.service.TaxService;

@RestController
@RequestMapping("/api/tax")
@CrossOrigin("*")
public class TaxController {

    @Autowired
    private TaxService taxService;

    @Autowired
    private TaxTransactionRepository transactionRepository;

    @GetMapping("/questions")
    public List<TaxQuestion> getQuestions() {
        return taxService.getAllQuestions();
    }

    @PostMapping("/calculate")
    public ResponseEntity<String> calculate(@RequestBody Map<String, Object> payload) {
        try {
            Long userId = Long.valueOf(payload.get("userId").toString());
            Long categoryId = Long.valueOf(payload.get("categoryId").toString());
            Double amount = Double.valueOf(payload.get("amount").toString());

            // Sekarang sudah sinkron: memanggil processTaxCalculation
            taxService.processTaxCalculation(userId, categoryId, amount);
            return ResponseEntity.ok("Perhitungan pajak berhasil disimpan!");
        } catch (NumberFormatException | NullPointerException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/onboarding-complete/{userId}")
    public ResponseEntity<String> complete(@PathVariable Long userId) {
        taxService.completeOnboarding(userId);
        return ResponseEntity.ok("Onboarding selesai!");
    }

    @GetMapping("/all")
    public List<TaxTransaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
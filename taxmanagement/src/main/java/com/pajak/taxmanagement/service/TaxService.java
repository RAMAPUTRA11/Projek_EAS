package com.pajak.taxmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pajak.taxmanagement.model.TaxCategory;
import com.pajak.taxmanagement.model.TaxQuestion;
import com.pajak.taxmanagement.model.TaxTransaction;
import com.pajak.taxmanagement.model.User;
import com.pajak.taxmanagement.repository.TaxCategoryRepository;
import com.pajak.taxmanagement.repository.TaxQuestionRepository;
import com.pajak.taxmanagement.repository.TaxTransactionRepository;
import com.pajak.taxmanagement.repository.UserRepository;

@Service
public class TaxService {

    @Autowired private TaxQuestionRepository questionRepository;
    @Autowired private TaxCategoryRepository categoryRepository;
    @Autowired private TaxTransactionRepository transactionRepository;
    @Autowired private UserRepository userRepository;

    public List<TaxQuestion> getAllQuestions() {
        return questionRepository.findAll();
    }

    // Nama method disamakan jadi processTaxCalculation agar sinkron dengan Controller
    public void processTaxCalculation(Long userId, Long categoryId, Double amount) {
        User user = userRepository.findById(userId).orElse(null);
        TaxCategory category = categoryRepository.findById(categoryId).orElse(null);

        if (user != null && category != null) {
            double calculatedTax = amount * (category.getBaseRate() / 100);

            TaxTransaction transaction = new TaxTransaction();
            transaction.setUser(user);
            transaction.setCategory(category);
            transaction.setTaxableAmount(amount);
            transaction.setCalculatedTax(calculatedTax);

            transactionRepository.save(transaction);
        }
    }

    public void completeOnboarding(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            user.setOnboarded(true); // Pastikan di model User namanya setOnboarded
            userRepository.save(user);
        }
    }
}
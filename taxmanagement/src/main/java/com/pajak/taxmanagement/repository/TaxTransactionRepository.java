package com.pajak.taxmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pajak.taxmanagement.model.TaxTransaction;

public interface TaxTransactionRepository extends JpaRepository<TaxTransaction, Long> {
    // Cari transaksi berdasarkan ID User
    List<TaxTransaction> findByUserId(Long userId);
}
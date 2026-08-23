package com.fraudsight.core_service.repository;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fraudsight.core_service.entity.Transaction;
import com.fraudsight.core_service.entity.TransactionStatus;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByCardId(String cardId);

    List<Transaction> findByCountry(String country);

    List<Transaction> findByStatus(TransactionStatus status);

    List<Transaction> findByTimestampBetween(Instant start, Instant end);

    List<Transaction> findByMerchantContainingIgnoreCase(String merchant);
}

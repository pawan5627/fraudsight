package com.fraudsight.core_service.entity;

import java.math.BigDecimal;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class TransactionTest {

    @Test
    void transactionShouldExposeCoreFields() {
        Instant timestamp = Instant.parse("2026-08-22T10:15:30Z");

        Transaction transaction = new Transaction();
        transaction.setAmount(new BigDecimal("125.50"));
        transaction.setCurrency("USD");
        transaction.setMerchant("Acme Market");
        transaction.setCardId("CARD-1234");
        transaction.setCountry("US");
        transaction.setTimestamp(timestamp);
        transaction.setStatus(TransactionStatus.PENDING);
        transaction.setRiskScore(new BigDecimal("0.42"));

        assertThat(transaction.getAmount()).isEqualByComparingTo(new BigDecimal("125.50"));
        assertThat(transaction.getCurrency()).isEqualTo("USD");
        assertThat(transaction.getMerchant()).isEqualTo("Acme Market");
        assertThat(transaction.getCardId()).isEqualTo("CARD-1234");
        assertThat(transaction.getCountry()).isEqualTo("US");
        assertThat(transaction.getTimestamp()).isEqualTo(timestamp);
        assertThat(transaction.getStatus()).isEqualTo(TransactionStatus.PENDING);
        assertThat(transaction.getRiskScore()).isEqualByComparingTo(new BigDecimal("0.42"));
    }
}

package com.fraudsight.core_service.entity;

import java.math.BigDecimal;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class SupportingEntitiesTest {

    @Test
    void supportingEntitiesShouldExposeCoreFields() {
        Instant now = Instant.parse("2026-08-22T11:30:00Z");

        User user = new User();
        user.setFirstName("Jane");
        user.setLastName("Doe");
        user.setEmail("jane.doe@example.com");
        user.setPhone("+15551234567");
        user.setCountry("US");

        Merchant merchant = new Merchant();
        merchant.setName("Acme Market");
        merchant.setCategory("Grocery");
        merchant.setCountry("US");
        merchant.setStatus("ACTIVE");

        Transaction transaction = new Transaction();
        transaction.setAmount(new BigDecimal("120.00"));
        transaction.setCurrency("USD");
        transaction.setMerchant("Acme Market");
        transaction.setCardId("CARD-1234");
        transaction.setCountry("US");
        transaction.setTimestamp(now);
        transaction.setStatus(TransactionStatus.FLAGGED);
        transaction.setRiskScore(new BigDecimal("0.87"));

        FlaggedTransaction flagged = new FlaggedTransaction();
        flagged.setTransaction(transaction);
        flagged.setUser(user);
        flagged.setMerchant(merchant);
        flagged.setReason("High risk velocity");
        flagged.setRiskScore(new BigDecimal("0.87"));
        flagged.setStatus("OPEN");
        flagged.setFlaggedAt(now);

        assertThat(user.getFirstName()).isEqualTo("Jane");
        assertThat(user.getEmail()).isEqualTo("jane.doe@example.com");
        assertThat(merchant.getName()).isEqualTo("Acme Market");
        assertThat(merchant.getCategory()).isEqualTo("Grocery");
        assertThat(flagged.getReason()).isEqualTo("High risk velocity");
        assertThat(flagged.getStatus()).isEqualTo("OPEN");
        assertThat(flagged.getRiskScore()).isEqualByComparingTo(new BigDecimal("0.87"));
        assertThat(flagged.getTransaction()).isSameAs(transaction);
        assertThat(flagged.getUser()).isSameAs(user);
        assertThat(flagged.getMerchant()).isSameAs(merchant);
    }
}

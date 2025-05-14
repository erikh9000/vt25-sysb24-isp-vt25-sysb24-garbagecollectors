package org.ics.JUnitTesting;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.ics.ejb.FinanceAgreement;
import org.ics.ejb.Payment;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PaymentTest {

    private Payment p1;

    private int expectedId;
    private LocalDate expectedDate;
    private BigDecimal expectedAmount;
    private FinanceAgreement expectedAgreement;

    @BeforeEach
    void setUp() throws Exception {
        expectedId = 10;
        expectedDate = LocalDate.of(2024, 12, 15);
        expectedAmount = new BigDecimal("1500.75");
        expectedAgreement = new FinanceAgreement();

        p1 = new Payment();
        p1.setId(expectedId);
        p1.setDate(expectedDate);
        p1.setAmount(expectedAmount);
        p1.setFinanceAgreement(expectedAgreement);
    }

    @AfterEach
    void tearDown() throws Exception {
        p1 = null;
    }

    @Test
    final void testGetId() {
        assertEquals(expectedId, p1.getId());
    }

    @Test
    final void testSetId() {
        int newId = 99;
        p1.setId(newId);
        assertEquals(newId, p1.getId());
    }

    @Test
    final void testGetDate() {
        assertEquals(expectedDate, p1.getDate());
    }

    @Test
    final void testSetDate() {
        LocalDate newDate = LocalDate.of(2025, 1, 1);
        p1.setDate(newDate);
        assertEquals(newDate, p1.getDate());
    }

    @Test
    final void testGetAmount() {
        assertEquals(expectedAmount, p1.getAmount());
    }

    @Test
    final void testSetAmount() {
        BigDecimal newAmount = new BigDecimal("2000.00");
        p1.setAmount(newAmount);
        assertEquals(newAmount, p1.getAmount());
    }

    @Test
    final void testGetFinanceAgreement() {
        assertEquals(expectedAgreement, p1.getFinanceAgreement());
    }

    @Test
    final void testSetFinanceAgreement() {
        FinanceAgreement newAgreement = new FinanceAgreement();
        p1.setFinanceAgreement(newAgreement);
        assertEquals(newAgreement, p1.getFinanceAgreement());
    }
}
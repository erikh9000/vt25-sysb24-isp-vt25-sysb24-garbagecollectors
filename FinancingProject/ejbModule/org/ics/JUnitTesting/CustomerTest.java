package org.ics.JUnitTesting;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import org.ics.ejb.Customer;
import org.ics.ejb.FinanceAgreement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CustomerTest {

    private Customer c1;
    

    private int expectedId;
    private String expectedNumber;
    private int expectedAge;
    private String expectedName;
    private String expectedPhone;
    private BigDecimal expectedSalary;
    private Set<FinanceAgreement> expectedAgreements;

    @BeforeEach
    void setUp() throws Exception {
        expectedId = 1;
        expectedNumber = "S0010";
        expectedAge = 30;
        expectedName = "Anna Andersson";
        expectedPhone = "0701234567";
        expectedSalary = new BigDecimal("45321.50");
        expectedAgreements = new HashSet<>();
        expectedAgreements.add(new FinanceAgreement());

        c1 = new Customer();
        c1.setId(expectedId);
        c1.setNumber(expectedNumber);
        c1.setAge(expectedAge);
        c1.setName(expectedName);
        c1.setPhoneNumber(expectedPhone);
        c1.setSalary(expectedSalary);
        c1.setFinanceAgreements(expectedAgreements);

        
    }

    @AfterEach
    void tearDown() throws Exception {
        c1 = null;
        
    }

    @Test
    final void testGetId() {
        assertEquals(expectedId, c1.getId());
    }

    @Test
    final void testSetId() {
        int newId = 99;
        c1.setId(newId);
        assertEquals(newId, c1.getId());
    }

    @Test
    final void testGetNumber() {
        assertEquals(expectedNumber, c1.getNumber());
    }

    @Test
    final void testSetNumber() {
        String newNumber = "S9999";
        c1.setNumber(newNumber);
        assertEquals(newNumber, c1.getNumber());
    }

    @Test
    final void testGetAge() {
        assertEquals(expectedAge, c1.getAge());
    }

    @Test
    final void testSetAge() {
        int newAge = 45;
        c1.setAge(newAge);
        assertEquals(newAge, c1.getAge());
    }

    @Test
    final void testGetName() {
        assertEquals(expectedName, c1.getName());
    }

    @Test
    final void testSetName() {
        String newName = "Test Testsson";
        c1.setName(newName);
        assertEquals(newName, c1.getName());
    }

    @Test
    final void testGetPhoneNumber() {
        assertEquals(expectedPhone, c1.getPhoneNumber());
    }

    @Test
    final void testSetPhoneNumber() {
        String newPhone = "0760000000";
        c1.setPhoneNumber(newPhone);
        assertEquals(newPhone, c1.getPhoneNumber());
    }

    @Test
    final void testGetSalary() {
        assertEquals(expectedSalary, c1.getSalary());
    }

    @Test
    final void testSetSalary() {
        BigDecimal newSalary = new BigDecimal("50000.00");
        c1.setSalary(newSalary);
        assertEquals(newSalary, c1.getSalary());
    }

    @Test
    final void testGetFinanceAgreements() {
        assertEquals(expectedAgreements, c1.getFinanceAgreements());
        assertTrue(c1.getFinanceAgreements().containsAll(expectedAgreements));
    }

    @Test
    final void testSetFinanceAgreements() {
        Set<FinanceAgreement> newSet = new HashSet<>();
        newSet.add(new FinanceAgreement());
        c1.setFinanceAgreements(newSet);
        assertEquals(newSet, c1.getFinanceAgreements());
    }
}
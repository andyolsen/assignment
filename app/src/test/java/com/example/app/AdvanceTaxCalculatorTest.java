package com.example.app;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdvanceTaxCalculatorTest {

    @Test
    void shouldCalculateTaxDeductionsCorrectly() {
        AdvanceTaxCalculator calculator = new AdvanceTaxCalculator();
        double result = calculator.calculateTaxDeductions(500_000.0, 35.0);
        assertEquals(175_000, result, 0.0001);
    }

    @Test
    void shouldCalculateNetSalaryCorrectly() {
        AdvanceTaxCalculator calculator = new AdvanceTaxCalculator();
        double result = calculator.calculateNetSalary(500_000.0, 35.0);
        assertEquals(325_000, result, 0.0001);
    }

    @Test
    void shouldCalculateNetSalaryViaTableCard() {
        AdvanceTaxCalculator calculator = new AdvanceTaxCalculator();
        double result = calculator.calculateNetSalaryViaTableCard(500_000.0);
        assertEquals(340_000, result, 0.0001);
    }

    @Test
    void shouldCalculateNetSalariesViaTableCard() {
        AdvanceTaxCalculator calculator = new AdvanceTaxCalculator();

        List<Double> result = calculator.calculateNetSalariesViaTableCard(List.of(500_000.0, 1_000_000.0, 1_500_000.0));
        List<Double> expected = List.of(340_000.0, 680_000.0, 1_020_000.0);

        for (int i = 0; i < expected.size(); i++) {
            assertEquals(expected.get(i), result.get(i), 0.0001);
        }
    }
}

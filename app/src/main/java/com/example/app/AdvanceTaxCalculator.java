package com.example.app;

import java.util.List;

public class AdvanceTaxCalculator {

    public double calculateTaxDeductions(double grossSalary, double percentageDeduction) {
        return grossSalary * percentageDeduction / 100.0;
    }

    public double calculateNetSalary(double grossSalary, double percentageDeduction) {
        return grossSalary - calculateTaxDeductions(grossSalary, percentageDeduction);
    }

    public double calculateNetSalaryViaTableCard(double grossSalary) {
        return AndysHypotheticalTableCard.calculateNetSalary(grossSalary);
    }

    public List<Double> calculateNetSalariesViaTableCard(List<Double> grossSalaries) {

        // Use Java streams to implicitly iterate over all items in grossSalaries list.
        // For each item, pass it into AndysHypotheticalTableCard.calculateNetSalary().
        // Collate net salaries into a result list.
        return grossSalaries
                .stream()
                .map(s -> AndysHypotheticalTableCard.calculateNetSalary(s))
                .toList();
    }

}


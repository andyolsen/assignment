package com.example.app;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/forskudd")
public class AdvanceTaxCalculatorController {

    @GetMapping("/nettoloenn")
    public ResponseEntity<Double> getNetSalary(@RequestParam("bruttoloenn") double grossSalary) {
        AdvanceTaxCalculator taxCalculator = new AdvanceTaxCalculator();
        double netSalary = taxCalculator.calculateNetSalaryViaTableCard(grossSalary);
        return ResponseEntity.ok().body(netSalary);
    }
}
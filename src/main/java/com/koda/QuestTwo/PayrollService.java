package com.koda.questtwo;

import java.util.List;

public class PayrollService {
    public long calculateTotalSalary(List<Employee> employees) {
        long totalSalary = 0;

        for (Employee n : employees) {
            var salary = n.calculateSalary();
            totalSalary += salary;
        }

        return totalSalary;
    }
}

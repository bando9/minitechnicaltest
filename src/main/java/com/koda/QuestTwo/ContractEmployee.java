package com.koda.questtwo;

public class ContractEmployee extends Employee {
    private String name;
    private long workingHours;
    private long hourlyRate;

    public ContractEmployee(String name, long workingHours, long hourlyRate) {
        if (workingHours < 0) {
            throw new IllegalArgumentException("working hour cannot be negative");
        }

        if (hourlyRate < 0) {
            throw new IllegalArgumentException("hour rate cannot be negative");
        }

        this.name = name;
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public long calculateSalary() {
        return this.workingHours * this.hourlyRate;
    }

}

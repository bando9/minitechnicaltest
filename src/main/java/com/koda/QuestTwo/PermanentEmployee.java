package com.koda.questtwo;

public class PermanentEmployee extends Employee {
    private String name;
    private long basicSalary;
    private long allowance;

    public PermanentEmployee(String name, long basicSalary, long allowance) {
        if (basicSalary < 0) {
            throw new IllegalArgumentException("salary cannot be negative");
        }

        if (allowance < 0) {
            throw new IllegalArgumentException("allowance cannot be negative");
        }

        this.name = name;
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    public long calculateSalary() {
        return this.basicSalary + this.allowance;
    }

}

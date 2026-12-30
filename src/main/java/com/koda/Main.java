package com.koda;

import java.util.List;
import java.util.Map;

import com.koda.questfour.Inventory;
import com.koda.questfour.OrderLine;

public class Main {
    public static void main(String[] args) {

        // ===== qustion 4

        Inventory inventory = new Inventory(Map.of(1, 10, 2, 5, 3, 8));
        List<OrderLine> items = List.of(
                new OrderLine(1, 6),
                new OrderLine(1, 5));
        System.out.println(inventory.processOrder(items));

        // ===== question 3

        // Product keyboard = new Product(1, "Keyboard", 300000);
        // Product mouse = new Product(2, "Mouse", 150000);
        // ShoppingCart cart = new ShoppingCart();
        // cart.addItem(keyboard, 2);
        // cart.addItem(mouse, 1);
        // cart.addItem(keyboard, 1);
        // System.out.println(cart.getTotalPrice());
        // cart.removeItem(1L);
        // System.out.println(cart.getTotalPrice());

        // List<Employee> employees = List.of(
        // new PermanentEmployee("Andi", 5000000, 500000),
        // new ContractEmployee("Budi", 120, 25000));
        // PayrollService service = new PayrollService();
        // System.out.println(service.calculateTotalSalary(employees));

        // BankAccount account = new BankAccount(100000);
        // account.deposit(50000);
        // account.withdraw(30000);
        // System.out.println(account.getBalance());

        // BankAccount account1 = new BankAccount(100000);
        // System.out.println(account1.withdraw(150000));
        // System.out.println(account1.deposit(-50000));
        // System.out.println(account1.getBalance());

    }
}
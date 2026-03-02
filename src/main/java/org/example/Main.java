package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String[] salesData = {"apple,10",
                "banana,5", "apple,15", "banana,20"};
        new SalesReport().generateReport(salesData);
    }
}

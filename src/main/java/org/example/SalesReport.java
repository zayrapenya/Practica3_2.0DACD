package org.example;

import java.util.HashMap;
import java.util.Map;

public class SalesReport {
    public Map<String, Integer> computeSales(String[] salesData) {
        Map<String, Integer> sales = new HashMap<>();
        for (String sale : salesData) {
            String[] parts = sale.split(",");
            if (parts.length != 2) continue;
            String product = parts[0].trim();
            int amount;
            try {
                amount = Integer.parseInt(parts[1].trim());
            } catch (NumberFormatException e) {
                continue;
            }

            sales.put(product, sales.getOrDefault(product, 0) + amount);
        }

        return sales;
    }
    public void printReport(Map<String, Integer> sales) {
        for (Map.Entry<String, Integer> entry : sales.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public void generateReport(String[] salesData) {
        Map<String, Integer> sales = computeSales(salesData);
        printReport(sales);
    }

}
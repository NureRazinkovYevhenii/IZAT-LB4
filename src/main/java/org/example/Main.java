package org.example;

public class Main {
    public static void main(String[] args) {
        DeliveryCalculator calculator = new DeliveryCalculator();

        calculator.loadRulesFromFile("prices.csv");

        int cost1 = calculator.calculateCost(0, 0, 3, 4);
        System.out.println("Вартість для відстані 5 км: " + cost1 + " грн (Очікуємо 50)");

        int cost2 = calculator.calculateCost(0, 0, 5, 12);
        System.out.println("Вартість для відстані 13 км: " + cost2 + " грн (Очікуємо 260)");
    }
}
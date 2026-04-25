package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class PriceRule {
    int maxDistance;
    int price;

    PriceRule(int maxDistance, int price) {
        this.maxDistance = maxDistance;
        this.price = price;
    }
}

class DeliveryCalculator {
    private List<PriceRule> rules = new ArrayList<>();
    private static final char UTF8_BOM = '\uFEFF';

    public void setRules(List<PriceRule> newRules) {
        this.rules = newRules;
    }
    public void loadRulesFromFile(String filePath) {
        rules.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String maxDistRaw = parts[0].trim();
                    if (!maxDistRaw.isEmpty() && maxDistRaw.charAt(0) == UTF8_BOM) {
                        maxDistRaw = maxDistRaw.substring(1);
                    }
                    int maxDist = Integer.parseInt(maxDistRaw);
                    int price = Integer.parseInt(parts[1].trim());
                    rules.add(new PriceRule(maxDist, price));
                }
            }
            System.out.println("Прайс-лист успішно завантажено з файлу!");
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    public double calculateDistance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    public int calculateCostForDistance(int roundedDist) {
        for (PriceRule rule : rules) {
            if (roundedDist <= rule.maxDistance) {
                if (rule.maxDistance == 9999) {
                    return roundedDist * rule.price;
                }
                return rule.price;
            }
        }
        return 0;
    }

    public int calculateCost(int x1, int y1, int x2, int y2) {
        double dist = calculateDistance(x1, y1, x2, y2);
        int roundedDist = (int) Math.ceil(dist);
        return calculateCostForDistance(roundedDist);
    }
}
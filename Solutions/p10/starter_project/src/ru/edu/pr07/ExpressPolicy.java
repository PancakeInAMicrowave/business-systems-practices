package ru.edu.pr07;
public class ExpressPolicy implements DeliveryPolicy {
    public boolean supports(DeliveryRequest r) {
        return r.type() == DeliveryType.EXPRESS
                && r.distanceKm() >= 0
                && r.weightKg() > 0
                && r.weightKg() <= 20;
    }

    public double calculateCost(DeliveryRequest r) {
        return 15 + r.distanceKm() * 30 + r.weightKg() * 30;
    }
}
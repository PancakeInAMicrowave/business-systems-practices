package ru.edu.pr07;
public class StandardCourierPolicy implements DeliveryPolicy {
    public boolean supports(DeliveryRequest r) {
        return r.type() == DeliveryType.STANDARD
                && r.distanceKm() >= 0
                && r.weightKg() > 0
                && r.weightKg() <= 50;
    }

    public double calculateCost(DeliveryRequest r) {
        return 200 + r.distanceKm() * 15 + r.weightKg() * 15;
    }
}
package ru.edu.pr07;
public class DeliveryPolicyFactory {
    public DeliveryPolicy get(DeliveryType type) {
        switch (type) {
            case STANDARD:
                return new StandardCourierPolicy();

            case EXPRESS:
                return new ExpressPolicy();

            case PICKUP:
                return new PickupPolicy();

            default:
                throw new IllegalArgumentException("Unknown delivery type");
        }
    }
}
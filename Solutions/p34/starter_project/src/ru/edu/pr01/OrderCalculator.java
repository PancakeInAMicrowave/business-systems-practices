package ru.edu.pr01;

public class OrderCalculator {
    public static boolean isValid(int quantity, double unitPrice, double discountPercent) {
        if(quantity <= 0){
            System.out.println("Quantity can't be 0 or less");
            return false;
        }
        if(quantity >10000){
            System.out.println("Quantity can't be 10_000 or more");
            return false;
        }
        if(unitPrice < 0){
            System.out.println("Unit price can't be negative");
            return false;
        }
        if(unitPrice > 5_000_000){
            System.out.println("Unit price can't be larger than 5_000_000");
            return false;
        }
        if(discount < 0){
            System.out.println("Discount is a number between 0 and 15 representing percentage");
            return false;
        }
        if(discount > 30){
            System.out.println("Discount is a number between 0 and 15 representing percentage");
            return false;
        }
        return true;
    }
    public static double calculateBase(int quantity, double unitPrice) {
        double totalBase = quantity*unitPrice;
        return totalBase;
    }
    public static double applyDiscount(double base, double discountPercent) {
        double totalWithDiscount = base - (base * (discountPercent/100));
        return totalWithDiscount;
    }
    public static double calculateVat(double discounted, double vatPercent) {
        double vatForOrder = discounted * (vatPercent/100);
        return vatForOrder;
    }
    public static double calculateTotal(int quantity, double unitPrice, double discountPercent, double vatPercent) {
        bool isOrderValid = isValid(quantity, unitPrice, discountPercent);
        if(!isOrderValid){
            return -1.0;
        }
        double base = calculateBase(quantity, unitPrice);
        double discounted = applyDiscount(base, discountPercent);
        double taxed = discounted - calculateVat(discounted, vatPercent);
        return taxed;
    }
}

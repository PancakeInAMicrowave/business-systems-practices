package ru.edu.pr04;
import java.util.*;
public class Order {
    private final Employee employee; private final List<OrderItem> items=new ArrayList<>(); private OrderStatus status=OrderStatus.DRAFT;
    public Order(Employee employee) { this.employee=Objects.requireNonNull(employee); }
    public void addProduct(Product product,int quantity) { 
        if(status==OrderStatus.CONFIRMED){
            return;
        }
        Objects.requireNonNull(product);
        if (quantity<=0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        for (OrderItem item : items) {
            if(item.getProduct().getId().equals(product.getId())) {
                int newQuantity = item.getQuantity() + quantity;
                if(newQuantity>1500){
                    throw new IllegalArgumentException("Maximum quantity is 1500");
                }
                item.setQuantity(newQuantity);
                return;
            }
        }
        if (quantity > 1500) {
            throw new IllegalArgumentException("Maximum quantity is 1500");
        }
        items.add(new OrderItem(product, quantity));
    }
    public void removeProduct(String productId) { 
        if(status==OrderStatus.CONFIRMED){
            return;
        }
        Iterator<OrderItem> iterator = items.iterator();

        while (iterator.hasNext()) {
            OrderItem item = iterator.next();

            if (item.getProduct().getId().equals(productId)) {
                iterator.remove();
                return;
            }
        }
    System.out.println("Warning: Product with ID " + productId + " not found.");
    }
    public double total() { 
        Iterator<OrderItem> iterator = items.iterator();
        double sum = 0;
        while (iterator.hasNext()) {
            OrderItem item = iterator.next();
            sum+=item.getLineTotal();
        }
        return sum;
    }
    public void confirm() { 
        status=OrderStatus.CONFIRMED; 
    }
    public List<OrderItem> getItems() { return List.copyOf(items); }
    public OrderStatus getStatus() { return status; }
}

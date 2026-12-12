package ru.edu.pr06;
import java.util.*;
public class Warehouse {
    private final Map<String, StockItem> items = new HashMap<>();
    private final List<StockMovement> movements = new ArrayList<>();

    public void addItem(StockItem item) {
        if (items.containsKey(item.getCode())) {
            throw new IllegalArgumentException("Item with code already exists");
        }
        items.put(item.getCode(), item);
    }

    public void receive(String code, int q) {
        StockItem item = items.get(code);
        if (item == null) {
            throw new IllegalArgumentException("Item not found");
        }
        if (q <= 0) {
            throw new IllegalArgumentException("Quantity is 0 or less");
        }
        item.increase(q);
        movements.add(new StockMovement(code, MovementType.RECEIVE, q));
    }

    public void issue(String code, int q) {
        StockItem item = items.get(code);
        if (item == null) {
            throw new IllegalArgumentException("Item not found");
        }
        if (q <= 0) {
            throw new IllegalArgumentException("Quantity is 0 or less");
        }
        if (item.getQuantity() < q) {
            throw new IllegalArgumentException("Not enough to issue");
        }
        item.decrease(q);
        movements.add(new StockMovement(code, MovementType.ISSUE, q)); //добавляем в историю
    }
    public List<StockItem> findByCategory(Category c) {
        return items.values().stream().filter(item -> item.getCategory() == c).toList();
    }
    public Map<Category, Integer> totalsByCategory() {
        //нужно создать map где key это категория а value это количество предметов в этой категории
        Set<Category> categories = new HashSet<>();
        for (StockItem item : items.values()) {
            categories.add(item.getCategory());
        }
        Map<Category, Integer> totals = new HashMap<>();
        for (Category category : categories) {
            int total = items.values().stream().filter(item -> item.getCategory() == category).mapToInt(StockItem::getQuantity).sum();
            totals.put(category, total);
        }
        return totals;
    }
}
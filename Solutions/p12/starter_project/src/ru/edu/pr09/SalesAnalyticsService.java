package ru.edu.pr09;
import java.util.*;
import java.util.stream.*;
public class SalesAnalyticsService {
    public List<Sale> topSales(List<Sale> sales, double min, int limit) {
    return sales.stream()
            .filter(s -> s.amount() >= min)
            .sorted(
                Comparator.comparingDouble(Sale::amount)
                        .reversed()
                        .thenComparing(Sale::manager)
            )
            .limit(limit)
            .toList();
}
    public Optional<Sale> maxSale(List<Sale> sales) {
        return sales.stream()
                .max(Comparator.comparingDouble(Sale::amount));
    }
    public Map<String, Double> totalsByManager(List<Sale> sales) {
        return sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::manager,
                        Collectors.summingDouble(Sale::amount)
                ));
    }
    public double averageByRegion(List<Sale> sales, String region) {
        return sales.stream()
                .filter(s -> s.region().equals(region))
                .mapToDouble(Sale::amount)
                .average()
                .orElse(0.0);
    }
}

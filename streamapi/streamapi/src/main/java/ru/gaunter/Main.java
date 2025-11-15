package ru.gaunter;

import ru.gaunter.model.Order;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );

        List<Map.Entry<String, Double>> top3Products = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProduct,
                        Collectors.summingDouble(Order::getCost)
                ))
                .entrySet()
                .stream()
                .sorted((entry1, entry2) -> Double.compare(entry2.getValue(), entry1.getValue()))
                .limit(3)
                .toList();

        for (int i = 0; i < top3Products.size(); i++) {
            Map.Entry<String, Double> entry = top3Products.get(i);
            System.out.println((i + 1) + ". " + entry.getKey() + " : " + entry.getValue());
        }
    }

}
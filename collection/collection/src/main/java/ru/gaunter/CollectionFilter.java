package ru.gaunter;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectionFilter {
    public static <T> T[] filter(T[] array, Filter<T> filter) {
        return Arrays.stream(array)
                .map(filter::apply)
                .toArray(size -> Arrays.copyOf(array, size));
    }

    public static <T> Map<T, Integer> countElements(T[] array) {
        return Arrays.stream(array)
                .collect(Collectors.groupingBy(
                        element -> element,
                        Collectors.summingInt(e -> 1)
                ));
    }

    public static void main(String[] args) {
        String[] arr = {"asdd","asdd", "ddssa", "gas"};
        Filter<String> toUpperCaseFilter = String::toUpperCase;

        String[] filteredWords = CollectionFilter.filter(arr, toUpperCaseFilter);
        System.out.println(Arrays.toString(filteredWords));


        Map<String, Integer> result1 = countElements(arr);
        System.out.println(result1);
    }
}

package ru.gaunter;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] arr = {"asdd", "ddssa", "gas"};
        Filter<String> toUpperCaseFilter = String::toUpperCase;

        String[] filteredWords = CollectionFilter.filter(arr, toUpperCaseFilter);

        System.out.println(Arrays.toString(filteredWords));
    }
}
package ru.gaunter;

public interface Filter <T> {
    T apply(T t);
}

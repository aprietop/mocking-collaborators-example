package com.example.bookstore;

public interface Validator<T> {

    boolean isValid(T element);
}

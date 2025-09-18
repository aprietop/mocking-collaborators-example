package com.example.bookstore;

import java.util.List;

public interface Repository<T> {
    List<T> findAll();

    boolean save(T element);
}

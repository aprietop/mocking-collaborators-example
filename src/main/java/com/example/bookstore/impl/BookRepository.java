package com.example.bookstore.impl;

import com.example.bookstore.Book;
import com.example.bookstore.Repository;
import jakarta.inject.Singleton;

import java.util.ArrayList;
import java.util.List;

@Singleton
public class BookRepository implements Repository<Book> {

    private final List<Book> books;

    public BookRepository() {
        this.books = new ArrayList<>();
    }

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public boolean save(Book book) {
        return books.add(book);
    }
}

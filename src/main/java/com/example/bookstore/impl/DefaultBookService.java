package com.example.bookstore.impl;

import com.example.bookstore.Book;
import com.example.bookstore.BookService;
import com.example.bookstore.Repository;
import com.example.bookstore.Validator;
import jakarta.inject.Singleton;

import java.util.List;

@Singleton
public class DefaultBookService implements BookService {

    private final Repository<Book> repository;
    private final Validator<Book> validator;

    public DefaultBookService(Repository<Book> repository, Validator<Book> validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Override
    public List<Book> listBooks() {
        return repository.findAll();
    }

    @Override
    public boolean saveBook(Book book) {
        return validator.isValid(book) && repository.save(book);
    }

    @Override
    public Validator<Book> getValidator() {
        return validator;
    }
}
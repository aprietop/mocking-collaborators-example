package com.example.bookstore.impl;


import com.example.bookstore.Book;
import com.example.bookstore.Validator;
import io.micronaut.core.util.StringUtils;
import jakarta.inject.Singleton;

@Singleton
public class SimpleBookValidator implements Validator<Book> {

    @Override
    public boolean isValid(Book book) {
        return StringUtils.isNotEmpty(book.author())
                && StringUtils.isNotEmpty(book.title())
                && StringUtils.isNotEmpty(book.isbn());
    }
}

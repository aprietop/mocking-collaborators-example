package com.example.bookstore.impl;


import com.example.bookstore.Book;
import com.example.bookstore.Validator;
import io.micronaut.context.annotation.Primary;
import io.micronaut.context.annotation.Secondary;
import io.micronaut.core.util.StringUtils;
import jakarta.inject.Singleton;
import org.slf4j.Logger;

import static org.slf4j.LoggerFactory.getLogger;

@Singleton
@Secondary
public class Isbn13BookValidator implements Validator<Book> {

    private static final Logger logger = getLogger(Isbn13BookValidator.class);

    @Override
    public boolean isValid(Book book) {
        return StringUtils.isNotEmpty(book.author())
                && StringUtils.isNotEmpty(book.title())
                && StringUtils.isNotEmpty(book.isbn())
                && isIsbnValid(book.isbn());
    }

    private boolean isIsbnValid(String isbn) {
        return isbn.matches("\\d{13}");
    }
}

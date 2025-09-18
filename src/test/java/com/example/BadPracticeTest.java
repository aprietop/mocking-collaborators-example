package com.example;

import com.example.bookstore.Book;
import com.example.bookstore.BookService;
import com.example.bookstore.Repository;
import com.example.bookstore.Validator;
import com.example.bookstore.impl.DefaultBookService;
import io.micronaut.context.ApplicationContext;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@MicronautTest(startApplication = false)
class BadPracticeTest {

    @Inject BookService bookService;
    @Inject ApplicationContext applicationContext;
    @Mock Repository<Book> repository;
    @Mock Validator<Book> validator;

    @BeforeEach
    void setUp() {
        bookService = new DefaultBookService(repository, validator);
    }

    @Test
    void testItIsNotNull() {
        assertNotNull(bookService);
    }

    @Test
    void testApplicationContext() {
        BookService provided = applicationContext.getBean(BookService.class);
        assertNotEquals(bookService, provided);
    }
}


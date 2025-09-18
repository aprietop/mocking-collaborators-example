package com.example;

import com.example.bookstore.Book;
import com.example.bookstore.BookService;
import com.example.bookstore.Repository;
import com.example.bookstore.Validator;
import com.example.bookstore.impl.DefaultBookService;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MockitoBookstoreTest {

    @Mock
    Repository<Book> repository;
    @Mock
    Validator<Book> validator;

    @Test
    void test() {
        when(repository.findAll()).thenReturn(List.of(new Book(
                "isbn-number",
                "some-book",
                "some-author")));
        DefaultBookService bookService = new DefaultBookService(repository, validator);
        List<Book> books = bookService.listBooks();
        assertFalse(books.isEmpty());
        assertEquals(1, books.size());
    }
}

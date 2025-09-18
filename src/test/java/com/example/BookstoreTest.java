package com.example;

import com.example.bookstore.Book;
import com.example.bookstore.BookService;
import com.example.bookstore.Repository;
import com.example.bookstore.Validator;
import com.example.bookstore.impl.SimpleBookValidator;
import io.micronaut.aop.InterceptedProxy;
import io.micronaut.test.annotation.MockBean;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.internal.util.MockUtil.isMock;

@MicronautTest(startApplication = false)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BookstoreTest {

    @Inject
    Repository<Book> repository;

    @Inject
    BookService bookService;

    @Inject
    Validator<Book> validator;

    @Test
    @Order(1)
    void insertBook() {
        Book book = new Book("", "Author 1", "ISBN 1");
        when(validator.isValid(book)).thenReturn(true);
        assertTrue(bookService.saveBook(book));
    }

    @Test
    @Order(2)
    void findAllBooks() {
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void providedBeans(){
        assertTrue(isMock(validator));
        assertInstanceOf(InterceptedProxy.class, bookService.getValidator());
        InterceptedProxy<?> validator1 = (InterceptedProxy<?>) bookService.getValidator();
        assertEquals(validator, validator1.interceptedTarget());
    }

    @MockBean(SimpleBookValidator.class)
    Validator<?> simpleBookValidator() {
        return mock(Validator.class);
    }

}

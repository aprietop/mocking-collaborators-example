package com.example.bookstore;

import java.util.List;

public interface BookService {
    List<Book> listBooks();

    boolean saveBook(Book book);

    Validator<Book> getValidator();
}

package com.example.bookstore;

public record Book(
        String isbn,
        String title,
        String author
) {
}

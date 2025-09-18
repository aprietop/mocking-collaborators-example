package com.example;

import com.example.bookstore.Book;
import com.example.bookstore.impl.DefaultBookService;
import io.micronaut.context.event.ApplicationEventListener;
import io.micronaut.runtime.server.event.ServerStartupEvent;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.slf4j.Logger;

import static org.slf4j.LoggerFactory.getLogger;

@Singleton
public class Startup implements ApplicationEventListener<ServerStartupEvent> {

    private static final Logger logger = getLogger(Startup.class);

    @Inject
    DefaultBookService bookService;

    @Override
    public void onApplicationEvent(ServerStartupEvent event) {
        boolean result = bookService.saveBook(new Book(
                "9780060935467", // isbn 13
                "How to kill a mockingbird",
                "Harper Lee"));
        result = result && bookService.saveBook(new Book(
                "9780606269582", // isbn 13
                "Mockingjay",
                "Suzanne Collins"));
        result = result && bookService.saveBook(new Book(
                "978154243", // isbn 9
                "The Adventures Of Mr. Mocker",
                "Thornton W. Burgess"));
        if (!result) {
            throw new RuntimeException("Error during startup");
        } else {
            logger.info("Application started");
        }

    }

}

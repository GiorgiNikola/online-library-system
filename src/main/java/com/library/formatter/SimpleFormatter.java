package com.library.formatter;

import com.library.domain.Book;

import java.util.List;
import java.util.stream.Collectors;

public class SimpleFormatter implements ResultFormatter{
    @Override
    public String formatBook(Book book) {
        return book.getTitle() + " | " + book.getAuthor();
    }
}

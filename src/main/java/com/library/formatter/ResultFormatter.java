package com.library.formatter;

import com.library.domain.Book;

import java.util.List;
import java.util.stream.Collectors;

public interface ResultFormatter {
    String formatBook(Book book);

    default String format(List<Book> books) {
        return books.stream()
                .map(this::formatBook)
                .collect(Collectors.joining("\n"));
    }
}

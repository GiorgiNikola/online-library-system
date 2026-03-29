package com.library.formatter;

import com.library.domain.Book;

import java.util.List;
import java.util.stream.Collectors;

public class GenreDecorator implements ResultFormatter{
    ResultFormatter wrapped;

    public GenreDecorator(ResultFormatter wrapped) {
        this.wrapped = wrapped;
    }


    @Override
    public String formatBook(Book book) {
        return wrapped.formatBook(book) + " | " + book.getGenre();
    }
}

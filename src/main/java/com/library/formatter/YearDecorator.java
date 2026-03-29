package com.library.formatter;

import com.library.domain.Book;

import java.util.List;

public class YearDecorator implements ResultFormatter{
    ResultFormatter wrapped;

    public YearDecorator(ResultFormatter wrapped) {
        this.wrapped = wrapped;
    }


    @Override
    public String formatBook(Book book) {
        return wrapped.formatBook(book) + " | " + book.getYear();
    }
}

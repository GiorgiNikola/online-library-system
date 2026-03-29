package com.library.formatter;

import com.library.domain.Book;

import java.util.List;

public class StateDecorator implements ResultFormatter{
    ResultFormatter wrapped;

    public StateDecorator(ResultFormatter wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String formatBook(Book book) {
        return wrapped.formatBook(book) + " | " + book.getStateName();
    }
}


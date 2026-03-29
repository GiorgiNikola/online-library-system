package com.library.state;

import com.library.domain.Book;
import com.library.domain.LibraryUser;

public class ReservedState implements BookState{

    @Override
    public void borrow(Book book, LibraryUser user) {
        book.notifyObservers("[NOTIFICATION] Book '" + book.getTitle() + "' is already Reserved");
    }

    @Override
    public void reserve(Book book, LibraryUser user) {
        book.notifyObservers("[NOTIFICATION] Book '" + book.getTitle() + "' is already Reserved");
    }

    @Override
    public void returnBook(Book book) {
        book.setBookState(new AvailableState());
        book.notifyObservers("[NOTIFICATION] Book '" + book.getTitle() + "' is returned");
    }

    @Override
    public String getStateName() {
        return "Reserved";
    }
}

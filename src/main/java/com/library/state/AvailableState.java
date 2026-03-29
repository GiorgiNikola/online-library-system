package com.library.state;

import com.library.domain.Book;
import com.library.domain.LibraryUser;

public class AvailableState implements BookState{


    @Override
    public void borrow(Book book, LibraryUser user) {
        book.setBookState(new BorrowedState());
        book.notifyObservers("[NOTIFICATION] Book '" + book.getTitle() + "' is now Borrowed");
    }

    @Override
    public void reserve(Book book, LibraryUser user) {
        book.setBookState(new ReservedState());
        book.notifyObservers("[NOTIFICATION] Book '" + book.getTitle() + "' Reserved by " + user.getName());
    }

    @Override
    public void returnBook(Book book) {
        System.out.println("Nothing to return — book is available");
        book.notifyObservers("[NOTIFICATION] Book '" + book.getTitle() + "' is Available");
    }

    @Override
    public String getStateName() {
        return "Available";
    }
}

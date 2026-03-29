package com.library.state;

import com.library.domain.Book;
import com.library.domain.LibraryUser;

public class BorrowedState implements BookState{

    @Override
    public void borrow(Book book, LibraryUser user) {
        book.notifyObservers("[NOTIFICATION] Book '" + book.getTitle() + "' is already Borrowed");
    }

    @Override
    public void reserve(Book book, LibraryUser user) {
        book.setBookState(new ReservedState());
        book.notifyObservers("[NOTIFICATION] Book '" + book.getTitle() + "' Reserved by " + user.getName());
    }

    @Override
    public void returnBook(Book book) {
        System.out.println("Book '" + book.getTitle() + "' returned");
        book.setBookState(new AvailableState()); // back to available
        book.notifyObservers("[NOTIFICATION] Book '" + book.getTitle() + "' is returned");
    }

    @Override
    public String getStateName() {
        return "Borrowed";
    }
}

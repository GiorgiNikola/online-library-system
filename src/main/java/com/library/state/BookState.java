package com.library.state;

import com.library.domain.Book;
import com.library.domain.LibraryUser;

public interface BookState {
    void borrow(Book book, LibraryUser user);
    void reserve(Book book, LibraryUser user);
    void returnBook(Book book);
    String getStateName();
}

package com.library.system;

import com.library.domain.Book;
import com.library.domain.LibraryUser;

import java.util.ArrayList;
import java.util.List;

public class LibrarySystem {
    private List<Book> books;
    private List<LibraryUser> users;
    private static LibrarySystem INSTANCE;

    private LibrarySystem() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public static LibrarySystem  getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new LibrarySystem();
        }
        return INSTANCE;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(LibraryUser user) {
        users.add(user);
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public List<LibraryUser> getAllUser() {
        return users;
    }
}

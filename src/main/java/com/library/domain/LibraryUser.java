package com.library.domain;

import com.library.observer.Observer;

public class LibraryUser implements Observer {
    private String name;
    private String email;

    public LibraryUser(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void borrow(Book book) {
        book.borrow(this);
    }

    public void reserve(Book book) {
        book.reserve(this);
    }

    public void returnBook(Book book) {
        book.returnBook();
    }

    @Override
    public void update(String event) {
        System.out.println(event);
    }
}

package com.library.domain;

import com.library.observer.Observable;
import com.library.state.AvailableState;
import com.library.state.BookState;

public class Book extends Observable {
    private final String id;
    private final String title;
    private final String author;
    private final String genre;
    private final int year;
    private final String description;
    private BookState bookState;

    private Book(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.author = builder.author;
        this.genre = builder.genre;
        this.year = builder.year;
        this.description = builder.description;
        this.bookState = new AvailableState();
    }

    public void setBookState(BookState bookState) {
        this.bookState = bookState;
    }

    public String getStateName() {
        return bookState.getStateName();
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getYear() {
        return year;
    }

    public BookState getBookState(){
        return this.bookState;
    }

    public void borrow(LibraryUser user) {
        bookState.borrow(this, user);
    }

    public void reserve(LibraryUser user) {
        bookState.reserve(this, user);
    }

    public void returnBook() {
        bookState.returnBook(this);
    }


    public static class Builder {
        private final String id;
        private final String title;
        private final String author;
        private String genre;
        private int year;
        private String description;
        private BookState bookState;

        public Builder(String id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }

        public Builder genre(String genre) {
            this.genre = genre;
            return this;
        }

        public Builder year(int year) {
            this.year = year;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Book build() {
            return new Book(this);
        }
    }
}

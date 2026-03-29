package com.library;

import com.library.domain.Book;
import com.library.domain.LibraryUser;
import com.library.formatter.ResultFormatter;
import com.library.formatter.SimpleFormatter;
import com.library.formatter.StateDecorator;
import com.library.formatter.YearDecorator;
import com.library.observer.EmailService;
import com.library.search.LibrarySearch;
import com.library.search.TitleSearchStrategy;
import com.library.system.LibrarySystem;

import java.util.List;

public class LibraryApplication {
    public static void main(String[] args) {

        LibrarySystem library = LibrarySystem.getInstance();

        Book book1 = new Book.Builder("1", "Clean Code", "Robert Martin")
                .genre("Programming")
                .year(2008)
                .build();
        Book book2 = new Book.Builder("2", "Design Patterns", "GoF")
                .genre("Programming")
                .year(1994)
                .build();
        Book book3 = new Book.Builder("3", "The Hobbit", "Tolkien")
                .genre("Fantasy")
                .year(1937)
                .build();

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        LibraryUser user1 = new LibraryUser("Giorgi", "giorgi@email.com");

        library.addUser(user1);


        book1.addObserver(user1);
        book1.addObserver(new EmailService("giorgi@email.com"));

        book1.borrow(user1);
        book1.borrow(user1);

        book1.returnBook();

        LibrarySearch search = new LibrarySearch(new TitleSearchStrategy());
        List<Book> results = search.search(library.getAllBooks(), "clean");

        ResultFormatter formatter = new StateDecorator(new YearDecorator(new SimpleFormatter()));
        System.out.println(formatter.format(results));

    }
}

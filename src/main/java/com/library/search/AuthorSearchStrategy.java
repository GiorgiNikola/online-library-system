package com.library.search;

import com.library.domain.Book;

import java.util.List;

public class AuthorSearchStrategy implements SearchStrategy{
    @Override
    public List<Book> search(List<Book> books, String query) {
        return books.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }
}

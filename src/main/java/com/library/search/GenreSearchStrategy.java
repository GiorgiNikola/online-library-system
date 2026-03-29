package com.library.search;

import com.library.domain.Book;

import java.util.List;

public class GenreSearchStrategy implements SearchStrategy{
    @Override
    public List<Book> search(List<Book> books, String query) {
        return books.stream()
                .filter(b -> b.getGenre().equalsIgnoreCase(query))
                .toList();
    }
}

package com.library.search;

import com.library.domain.Book;

import java.util.List;

public class TitleSearchStrategy implements SearchStrategy{
    @Override
    public List<Book> search(List<Book> books, String query) {
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }
}

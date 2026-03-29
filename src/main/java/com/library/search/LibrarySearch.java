package com.library.search;

import com.library.domain.Book;
import com.library.system.LibrarySystem;

import java.util.List;

public class LibrarySearch {
    SearchStrategy searchStrategy;

    public LibrarySearch(SearchStrategy searchStrategy) {
        this.searchStrategy = searchStrategy;
    }

    public void setSearchStrategy(SearchStrategy searchStrategy) {
        this.searchStrategy = searchStrategy;
    }

    public List<Book> search(List<Book> books, String query){
        return searchStrategy.search(books, query);
    }
}

package com.library.service.repositories;

import com.library.service.models.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.TreeMap;

@Repository
public class LibraryImpl implements Library {
    private final TreeMap<String, Book> libMap =  new TreeMap<>();

    @Override
    public Book getBook(String Name) {
        return libMap.get(Name);
    }

    @Override
    public boolean setBook(String Name, Book book) {
        if (this.libMap.containsKey(Name)) {

            return false;

        }
        this.libMap.put(Name, book);
        return true;
    }
    public void populate(ArrayList<Book> data) {
        for (Book bok : data) {
            this.libMap.put(bok.Title, bok);
        }
    }
    public Collection<Book> getAll() {

        return this.libMap.values();
    }
}

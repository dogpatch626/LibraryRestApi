package com.library.service.repositories;

import com.library.service.models.Book;

public interface Library {
    public Book getBook(String Name);

    public boolean setBook(String Name, Book book);
}

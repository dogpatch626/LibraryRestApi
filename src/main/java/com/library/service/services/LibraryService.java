package com.library.service.services;

import com.library.service.models.ApiResponse;
import com.library.service.models.Book;
import com.library.service.repositories.LibraryImpl;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.Collection;

@Service
public class LibraryService {

    private final LibraryImpl library;

    @PostConstruct
    public ArrayList<Book> getKing() {
        RestClient myClient = RestClient.create();
        ApiResponse response = null;
        ArrayList<Book> book = null;
        try {
            response = myClient.get().uri("https://stephen-king-api.onrender.com/api/books").retrieve().body(ApiResponse.class);
            if (response != null) {
                book = response.getData();
//                System.out.println(book);
                library.populate(book);
            }


        } catch (Exception e) {
            System.err.println(e);
        }
        return book;
    }

    @Autowired
    public LibraryService(final LibraryImpl library) {
        this.library = library;
    }

    public Collection<Book> getAllBooks() {
        return this.library.getAll();
    }

    public boolean setBook(Book book) {
        return this.library.setBook(book.Title, book);
    }
}

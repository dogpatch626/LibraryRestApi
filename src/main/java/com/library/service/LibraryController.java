package com.library.service;

import com.library.service.models.Book;
import com.library.service.services.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collection;

@RestController
@RequestMapping("/api")
public class LibraryController {
    private final LibraryService libraryService;

    @Autowired
    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/all")
    public ArrayList<Book> getAll() {
        return this.libraryService.getKing();
    }

    @GetMapping("/")
    public Collection<Book> index() {
        return this.libraryService.getAllBooks();
    }
}

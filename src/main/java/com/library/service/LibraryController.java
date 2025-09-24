package com.library.service;

import com.library.service.models.Book;
import com.library.service.services.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/")
    public ResponseEntity<String> addBook(@RequestBody Book book) {

        boolean setPassedBook = this.libraryService.setBook(book);

        if(setPassedBook) {
            return ResponseEntity.ok("Book added");
        }
        return ResponseEntity.status(409).body("Book already exists");

    }

}

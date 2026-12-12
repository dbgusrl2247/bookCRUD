package com.jvision._7.api;

import com.jvision._7.dto.BookForm;
import com.jvision._7.entity.Book;
import com.jvision._7.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BooksApiController {

    private final BookService bookService;

    @GetMapping
    public List<Book> index() {
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public Book detail(@PathVariable Long id) {
        return bookService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody BookForm form) {
        Book book = bookService.create(form);
        return ResponseEntity.created(URI.create("/api/books/" + book.getId())).body(book);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody BookForm form) {
        return bookService.update(id, form);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        bookService.delete(id);
    }
}

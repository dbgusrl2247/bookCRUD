package com.jvision._7.controller;

import com.jvision._7.dto.BookForm;
import com.jvision._7.entity.Book;
import com.jvision._7.entity.Comment;
import com.jvision._7.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Controller
@RequiredArgsConstructor
public class BookController {

    private static final DateTimeFormatter COMMENT_TIME_FORMAT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withZone(ZoneId.of("Asia/Seoul"));

    private final BookService bookService;

    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    @GetMapping("/books")
    public String index(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "books/index";
    }

    @GetMapping("/books/new")
    public String newBook() {
        return "books/new";
    }

    @PostMapping("/books")
    public String create(@ModelAttribute BookForm form) {
        return "redirect:/books/" + bookService.create(form).getId();
    }

    @GetMapping("/books/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findById(id));
        model.addAttribute("comments", bookService.findComments(id).stream()
                .map(comment -> new CommentView(comment.getContent(), comment.getCreatedAt() == null
                        ? "작성 시간 미기록"
                        : COMMENT_TIME_FORMAT.format(comment.getCreatedAt())))
                .toList());
        model.addAttribute("commentMaxLength", Comment.MAX_LENGTH);
        return "books/detail";
    }

    @GetMapping("/books/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findById(id));
        return "books/edit";
    }

    @PostMapping("/books/{id}")
    public String update(@PathVariable Long id, @ModelAttribute BookForm form) {
        Book book = bookService.update(id, form);
        return "redirect:/books/" + book.getId();
    }

    @PostMapping("/books/{id}/delete")
    public String delete(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/books";
    }

    @PostMapping("/books/{id}/comments")
    public String addComment(@PathVariable Long id, @RequestParam String content) {
        bookService.addComment(id, content);
        return "redirect:/books/" + id;
    }

    public record CommentView(String content, String writtenAt) {
    }
}

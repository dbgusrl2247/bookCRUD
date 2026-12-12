package com.jvision._7.service;

import com.jvision._7.dto.BookForm;
import com.jvision._7.entity.Book;
import com.jvision._7.entity.Comment;
import com.jvision._7.repository.BookRepository;
import com.jvision._7.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final CommentRepository commentRepository;

    public List<Book> findAll() {
        return bookRepository.findAll(Sort.by("id"));
    }

    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "도서를 찾을 수 없습니다."));
    }

    public Book create(BookForm form) {
        validate(form);
        return bookRepository.save(new Book(null, form.title(), form.author(), form.publisher(), form.price()));
    }

    @Transactional
    public Book update(Long id, BookForm form) {
        Book book = findById(id);
        validate(form);
        book.update(form.title(), form.author(), form.publisher(), form.price());
        return book;
    }

    @Transactional
    public void delete(Long id) {
        Book book = findById(id);
        commentRepository.deleteByBookId(id);
        bookRepository.delete(book);
    }

    public List<Comment> findComments(Long bookId) {
        return commentRepository.findByBookIdOrderByIdAsc(bookId);
    }

    @Transactional
    public void addComment(Long bookId, String content) {
        String line = content.strip();
        if (line.isEmpty() || line.length() > Comment.MAX_LENGTH || line.lines().count() != 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "한줄평은 1자 이상 255자 이하의 한 줄로 입력하세요.");
        }
        commentRepository.save(new Comment(findById(bookId), line));
    }

    private void validate(BookForm form) {
        if (form.title() == null || form.title().isBlank()
                || form.author() == null || form.author().isBlank()
                || form.publisher() == null || form.publisher().isBlank()
                || form.price() == null || !Double.isFinite(form.price()) || form.price() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "제목, 저자, 출판사와 0 이상의 가격을 입력하세요.");
        }
    }
}

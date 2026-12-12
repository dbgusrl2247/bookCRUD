package com.jvision._7.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Getter
@NoArgsConstructor
public class Comment {

    public static final int MAX_LENGTH = 255;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(nullable = false, length = MAX_LENGTH)
    private String content;

    @Column(updatable = false)
    private Instant createdAt;

    public Comment(Book book, String content) {
        this.book = book;
        this.content = content;
        this.createdAt = Instant.now();
    }
}

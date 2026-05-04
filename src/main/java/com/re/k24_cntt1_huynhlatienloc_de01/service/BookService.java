package com.re.k24_cntt1_huynhlatienloc_de01.service;

import com.re.k24_cntt1_huynhlatienloc_de01.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public List<Book> search(String keyword) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        return books.values().stream()
                .filter(book -> normalizedKeyword.isBlank()
                        || containsIgnoreCase(book.getTitle(), normalizedKeyword)
                        || containsIgnoreCase(book.getAuthor(), normalizedKeyword))
                .sorted(Comparator.comparing(Book::getId))
                .map(this::copy)
                .toList();
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id)).map(this::copy);
    }

    public Book create(Book book) {
        Book saved = copy(book);
        saved.setId(sequence.getAndIncrement());
        books.put(saved.getId(), saved);
        return copy(saved);
    }

    public boolean update(Long id, Book book) {
        if (!books.containsKey(id)) {
            return false;
        }
        Book updated = copy(book);
        updated.setId(id);
        books.put(id, updated);
        return true;
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }

    private boolean containsIgnoreCase(String value, String keyword) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(keyword);
    }

    private Book copy(Book source) {
        Book book = new Book();
        book.setId(source.getId());
        book.setTitle(source.getTitle());
        book.setAuthor(source.getAuthor());
        book.setGenre(source.getGenre());
        book.setYear(source.getYear());
        book.setPages(source.getPages());
        book.setPublisher(source.getPublisher());
        return book;
    }
}

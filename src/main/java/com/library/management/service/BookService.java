package com.library.management.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.library.management.model.Book;
import com.library.management.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public void saveBook(Book book) {
        repo.save(book);
    }

    public void deleteBook(Long id) {
        repo.deleteById(id);
    }

    public Book getBookById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
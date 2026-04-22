package com.library.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.library.management.model.Book;
import com.library.management.service.BookService;

@Controller
public class BookController {

    @Autowired
    private BookService service;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("books", service.getAllBooks());
        return "index";
    }

    @GetMapping("/new")
    public String showNewBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add_book";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book) {
        book.setStatus("Available");
        service.saveBook(book);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
        return "redirect:/";
    }

    @GetMapping("/issue/{id}")
    public String issueBook(@PathVariable Long id) {
        Book book = service.getBookById(id);
        book.setStatus("Issued");
        service.saveBook(book);
        return "redirect:/";
    }

    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {
        Book book = service.getBookById(id);
        book.setStatus("Available");
        service.saveBook(book);
        return "redirect:/";
    }
}

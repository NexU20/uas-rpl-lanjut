package com.example.uas_project.services;

import com.example.uas_project.models.Book;
import com.example.uas_project.repositories.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /* ------------------------------------------
     *  METHODS DIPAKAI OLEH BookController
     * ------------------------------------------ */

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Book exist = bookRepository.findById(id).orElse(null);
        if (exist == null) return null;

        exist.setTitle(book.getTitle());
        exist.setAuthor(book.getAuthor());
        exist.setYear(book.getYear());

        return bookRepository.save(exist);
    }

    public boolean deleteBook(Long id) {
        if (!bookRepository.existsById(id)) return false;
        bookRepository.deleteById(id);
        return true;
    }


    /* ------------------------------------------
     *  METHODS DIPAKAI OLEH BookApiController
     * ------------------------------------------ */

    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    public Book getById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book create(Book book) {
        return bookRepository.save(book);
    }

    public Book update(Long id, Book book) {
        Book exist = bookRepository.findById(id).orElse(null);
        if (exist == null) return null;

        exist.setTitle(book.getTitle());
        exist.setAuthor(book.getAuthor());
        exist.setYear(book.getYear());

        return bookRepository.save(exist);
    }

    public boolean delete(Long id) {
        if (!bookRepository.existsById(id)) return false;
        bookRepository.deleteById(id);
        return true;
    }
}

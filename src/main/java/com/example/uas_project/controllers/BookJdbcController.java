package com.example.uas_project.controllers;

import com.example.uas_project.models.Book;
import com.example.uas_project.services.BookJdbcService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jdbc/books")
public class BookJdbcController {

    private final BookJdbcService jdbcService;

    public BookJdbcController(BookJdbcService jdbcService) {
        this.jdbcService = jdbcService;
    }

    @GetMapping
    public List<Book> getAll() {
        return jdbcService.getAllBooksJDBC();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return jdbcService.getBookByIdJDBC(id);
    }

    @PostMapping
    public String insert(@RequestBody Book book) {
        jdbcService.insertBookJDBC(book);
        return "Inserted via JDBC";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody Book book) {
        jdbcService.updateBookJDBC(id, book);
        return "Updated via JDBC";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        jdbcService.deleteBookJDBC(id);
        return "Deleted via JDBC";
    }
}

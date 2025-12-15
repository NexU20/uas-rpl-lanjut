package com.example.uas_project.controllers;

import com.example.uas_project.dto.ApiResponse;
import com.example.uas_project.dto.BookDto;
import com.example.uas_project.models.Book;
import com.example.uas_project.services.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/books")
public class BookApiController {

    private final BookService bookService;

    public BookApiController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ApiResponse<List<BookDto>> getAll() {
        List<BookDto> list = bookService.getAll().stream()
                .map(b -> new BookDto(b.getId(), b.getTitle(), b.getAuthor(), b.getYear()))
                .collect(Collectors.toList());

        return ApiResponse.ok(list);
    }

    @GetMapping("/{id}")
    public ApiResponse<BookDto> getOne(@PathVariable Long id) {
        Book book = bookService.getById(id);
        if (book == null) return ApiResponse.fail("Book not found");

        return ApiResponse.ok(
                new BookDto(book.getId(), book.getTitle(), book.getAuthor(), book.getYear())
        );
    }

    @PostMapping
    public ApiResponse<BookDto> create(@RequestBody BookDto dto) {
        Book newBook = new Book();
        newBook.setTitle(dto.getTitle());
        newBook.setAuthor(dto.getAuthor());
        newBook.setYear(dto.getYear());

        Book saved = bookService.create(newBook);

        return ApiResponse.ok(
                new BookDto(saved.getId(), saved.getTitle(), saved.getAuthor(), saved.getYear())
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<BookDto> update(@PathVariable Long id, @RequestBody BookDto dto) {

        Book updated = bookService.update(id, new Book(dto.getTitle(), dto.getAuthor(), dto.getYear()));

        if (updated == null) return ApiResponse.fail("Book not found");

        return ApiResponse.ok(
                new BookDto(updated.getId(), updated.getTitle(), updated.getAuthor(), updated.getYear())
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        boolean deleted = bookService.delete(id);

        if (!deleted) return ApiResponse.fail("Book not found");

        return ApiResponse.ok("Deleted successfully");
    }
}

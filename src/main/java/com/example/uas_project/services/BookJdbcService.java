package com.example.uas_project.services;

import com.example.uas_project.models.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Service
public class BookJdbcService {

    private final JdbcTemplate jdbc;

    public BookJdbcService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Row Mapper
    private Book mapRow(ResultSet rs, int rowNum) throws SQLException {
        Book book = new Book();
        book.setId(rs.getLong("id"));
        book.setTitle(rs.getString("title"));
        book.setAuthor(rs.getString("author"));
        return book;
    }

    // GET ALL (JDBC)
    public List<Book> getAllBooksJDBC() {
        String sql = "SELECT * FROM books";
        return jdbc.query(sql, this::mapRow);
    }

    // GET BY ID (JDBC)
    public Book getBookByIdJDBC(Long id) {
        String sql = "SELECT * FROM books WHERE id = ?";
        return jdbc.queryForObject(sql, this::mapRow, id);
    }

    // INSERT (JDBC)
    public int insertBookJDBC(Book book) {
        String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
        return jdbc.update(sql, book.getTitle(), book.getAuthor());
    }

    // UPDATE (JDBC)
    public int updateBookJDBC(Long id, Book book) {
        String sql = "UPDATE books SET title = ?, author = ? WHERE id = ?";
        return jdbc.update(sql,
                book.getTitle(),
                book.getAuthor(),
                id
        );
    }

    // DELETE (JDBC)
    public int deleteBookJDBC(Long id) {
        String sql = "DELETE FROM books WHERE id = ?";
        return jdbc.update(sql, id);
    }

}

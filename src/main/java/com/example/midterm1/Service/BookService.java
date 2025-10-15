package com.example.midterm1.Service;

import com.example.midterm1.model.Book;

import java.util.List;

public interface BookService {
    List<Book> getAll();
    void addBook(Book book);
    void updateBook(Long id , Book book);
    void deleteBook(Long id);
}

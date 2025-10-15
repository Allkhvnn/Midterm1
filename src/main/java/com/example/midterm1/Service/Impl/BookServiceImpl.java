package com.example.midterm1.Service.Impl;


import com.example.midterm1.Service.BookService;
import com.example.midterm1.model.Book;
import com.example.midterm1.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    @Override
    public List<Book> getAll(){
        return bookRepository.findAll();
    }

    @Override
    public void addBook(Book book) {
        bookRepository.save(book);
    }

    @Override
    public void updateBook(Long id, Book book) {
        Book updated = bookRepository.findById(id).orElse(null);
        updated.setTitle(book.getTitle());
        updated.setAuthor(book.getAuthor());
        updated.setPublisher(book.getPublisher());
        updated.setYear(book.getYear());
        bookRepository.save(updated);
    }
    @Override
    public void deleteBook(Long id){
        bookRepository.deleteById(id);
    }
}

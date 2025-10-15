package com.example.midterm1.Service.Impl;

import com.example.midterm1.Service.AuthorService;
import com.example.midterm1.model.Author;
import com.example.midterm1.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public void addAuthor(Author author) {
        authorRepository.save(author);
    }

    @Override
    public void updateAuthor(Long id, Author author) {
        Author updated = authorRepository.findById(author.getId()).get();
        updated.setName(author.getName());
        authorRepository.save(updated);
    }
    @Override
    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }
}

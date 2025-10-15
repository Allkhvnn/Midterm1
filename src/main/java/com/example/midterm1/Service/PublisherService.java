package com.example.midterm1.Service;

import com.example.midterm1.model.Publisher;

import java.util.List;

public interface PublisherService {
    List<Publisher> getAll();
    Publisher getById(Long id);
    void updatePublisher(Long id,Publisher publisher);
    void deletePublisher(Long id);
    void addPublisher(Publisher publisher);
}

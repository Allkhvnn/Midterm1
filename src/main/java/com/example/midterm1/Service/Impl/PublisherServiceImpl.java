package com.example.midterm1.Service.Impl;

import com.example.midterm1.Service.PublisherService;
import com.example.midterm1.model.Publisher;
import com.example.midterm1.repository.PublisherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;

    @Override
    public List<Publisher> getAll(){
        return publisherRepository.findAll();
    }
    @Override
    public Publisher getById(Long id){
        return publisherRepository.findById(id).orElse(null);
    }

    @Override
    public void addPublisher(Publisher publisher){
        publisherRepository.save(publisher);
    }

    @Override
    public void updatePublisher(Long id, Publisher publisher){
        Publisher updated = publisherRepository.findById(publisher.getId()).orElse(null);
        updated.setName(publisher.getName());
        publisherRepository.save(updated);
    }
    @Override
    public void deletePublisher(Long id){
        publisherRepository.deleteById(id);
    }
}

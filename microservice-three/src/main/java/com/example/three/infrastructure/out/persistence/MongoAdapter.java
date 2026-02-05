package com.example.three.infrastructure.out.persistence;

import com.example.three.domain.model.ProcessData;
import com.example.three.domain.port.DataRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

interface SpringMongoRepo extends MongoRepository<ProcessData, String> {
}

@Component
public class MongoAdapter implements DataRepository {

    private final SpringMongoRepo repo;

    public MongoAdapter(SpringMongoRepo repo) {
        this.repo = repo;
    }

    @Override
    public ProcessData save(ProcessData data) {
        return repo.save(data);
    }

    @Override
    public java.util.List<ProcessData> findAll() {
        return repo.findAll();
    }
}

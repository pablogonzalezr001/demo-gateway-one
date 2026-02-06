package com.example.three.application;

import com.example.three.domain.model.ProcessData;
import com.example.three.domain.port.DataRepository;
import com.example.three.domain.port.ExternalService;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class ProcessService {

    private final DataRepository repository;
    private final ExternalService externalService;

    public ProcessService(DataRepository repository, ExternalService externalService) {
        this.repository = repository;
        this.externalService = externalService;
    }

    public ProcessData executeProcess() {
        String externalData = externalService.fetchData();
        String result = "Processed: " + externalData;
        ProcessData data = new ProcessData(UUID.randomUUID().toString(), result);
        return repository.save(data);
    }

    public void processEvent(String message) {
        ProcessData data = new ProcessData(UUID.randomUUID().toString(), message);
        repository.save(data);
    }
}

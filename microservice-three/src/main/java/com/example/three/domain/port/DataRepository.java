package com.example.three.domain.port;

import com.example.three.domain.model.ProcessData;
import java.util.List;

public interface DataRepository {
    ProcessData save(ProcessData data);

    List<ProcessData> findAll();
}

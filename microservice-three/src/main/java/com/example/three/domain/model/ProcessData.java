package com.example.three.domain.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "process_data")
public record ProcessData(@Id String id, String result) {
}

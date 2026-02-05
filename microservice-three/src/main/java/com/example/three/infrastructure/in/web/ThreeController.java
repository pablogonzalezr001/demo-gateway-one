package com.example.three.infrastructure.in.web;

import com.example.three.application.ProcessService;
import com.example.three.domain.model.ProcessData;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/three")
public class ThreeController {

    private final ProcessService service;

    public ThreeController(ProcessService service) {
        this.service = service;
    }

    @GetMapping("/process")
    public ProcessData process() {
        return service.executeProcess();
    }
}

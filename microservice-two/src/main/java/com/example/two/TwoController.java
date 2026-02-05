package com.example.two;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/two")
public class TwoController {

    @GetMapping("/message")
    public TwoResponse message() {
        return new TwoResponse("Hola desde Microservicio Two!");
    }
}

record TwoResponse(String content) {
}

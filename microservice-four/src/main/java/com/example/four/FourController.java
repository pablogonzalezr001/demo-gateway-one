package com.example.four;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/four")
public class FourController {

    @GetMapping("/data")
    public FourResponse data() {
        return new FourResponse("Datos desde Microservice Four (8084)");
    }
}

record FourResponse(String data) {
}

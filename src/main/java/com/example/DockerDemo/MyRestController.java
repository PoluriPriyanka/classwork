package com.example.DockerDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyRestController {

    @GetMapping("hello")
    public String getMessage()
    {
        return "Hello world!!!!";
    }
}

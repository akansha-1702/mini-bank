package com.minibank.mini_bank;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(){
        return "Hello, Super Bank!";
    }

    @GetMapping("/status")
    public String status(){
        return "Bank is open";
    }
}

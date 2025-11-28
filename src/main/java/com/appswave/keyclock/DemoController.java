package com.appswave.keyclock;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/demo")
public class DemoController {

    @GetMapping
    public String hello() {
        return "Hello, World! From Keyclock secured endpoint.";
    }

    @GetMapping("/public")
    public String helloPublic() {
        return "Hello, World! From Public endpoint. -- Admin";
    }
}

package com.vti.controlller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // GET /hello  -> "Hello World"
    @GetMapping("/hello")
    public String getHello() {
        return "Hello World";
    }

    // GET /hello/{name} -> "Hello {name}"
    @GetMapping("/hello/{name}")
    public String getHelloWithName(@PathVariable("name") String name) {
        return "Hello " + name;
    }
}

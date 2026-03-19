package org.example.webbdemo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

//@ResponseBody + @Controller = @RestController
@RestController
public class HelloController {

    @GetMapping("/")
    public Hello sayHello(){
        return new Hello("Kalle", LocalDateTime.now());
    }

    record Hello(String name, LocalDateTime time){}
}

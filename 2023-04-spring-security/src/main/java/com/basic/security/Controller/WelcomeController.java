package com.basic.security.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/welcome")
public class WelcomeController {

    @RequestMapping("/sayhii")
    public String sayHello(){
        return "Hi From Spring";
    }

    @RequestMapping("/protected")
    // @PreAuthorize("hasR")    
    public String saySecret(){
        return "Virat kohli is the best";
    }
    
}

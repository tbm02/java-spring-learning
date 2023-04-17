package com.basic.security.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    @GetMapping({"","/"})
    public String getAllDoctors(){{
        System.out.println("HII we ");
        return "List Of all doctors";
    }}
    
}

package com.basic.security.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hospital")
public class HospitalController {

    @GetMapping({"/",""})
    public String getAllHospitals(){
        return "Here is the list of all hospitals";
    }

    
    
}

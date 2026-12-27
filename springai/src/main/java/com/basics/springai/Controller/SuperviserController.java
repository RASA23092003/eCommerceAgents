package com.basics.springai.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.basics.springai.Superviser.SuperviserAgent;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/superviser")
public class SuperviserController {
    
    private  SuperviserAgent superviserAgent;
    SuperviserController(SuperviserAgent superviserAgent){
        this.superviserAgent=superviserAgent;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String question) {
        return superviserAgent.handleCustomerMessage(question);
    }
    
}

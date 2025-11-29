package com.example.hexa.in;

import com.example.hexa.core.service.BusinessDomainService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    private final BusinessDomainService businessDomainService;

    public Controller(BusinessDomainService businessDomainService) {
        this.businessDomainService = businessDomainService;
    }

    @PostMapping
    public void save() {
        businessDomainService.save();
    }

    @GetMapping("/{id}")
    public void get(@PathVariable String id) {
        businessDomainService.get(id);
    }
}

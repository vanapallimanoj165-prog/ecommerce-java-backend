package com.manoj.website.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.manoj.website.service.StoreService;

@RestController
public class StoreController {

    private StoreService service;

    public StoreController(StoreService service) {
        this.service = service;
    }
    @GetMapping(value = "/load")
    public String load(){
        return service.load();
    }
}

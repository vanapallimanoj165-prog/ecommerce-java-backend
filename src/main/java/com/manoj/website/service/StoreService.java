package com.manoj.website.service;

import com.manoj.website.repository.StoreRepo;
import org.springframework.stereotype.Service;

@Service
public class StoreService {
    private StoreRepo repo;
    public String load(){
        return "welsome to ecommerse website";
    }
}

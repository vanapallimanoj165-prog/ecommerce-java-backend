package com.manoj.website.controller;

import com.manoj.website.model.Product;
import org.springframework.web.bind.annotation.*;
import com.manoj.website.service.StoreService;
import java.util.List;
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
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Integer id){
        return service.getProduct(id);
    }
    @PostMapping("/product")
    public Product addProduct(@RequestBody Product product){
       return service.addProduct(product);
    }
    @GetMapping("/product")
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }
    @DeleteMapping("/{id}")
    public String  deleteproduct(@PathVariable Integer id){
         service.deleteProduct(id);
         return "deleted successfully";
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Integer id,@RequestBody Product product){
        return service.updateproduct(id,product);
    }
}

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
    @GetMapping(value = "/products/load")
    public String load(){
        return service.load();
    }
    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable Integer id){
        return service.getProduct(id);
    }
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product){
       return service.addProduct(product);
    }
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }
    @DeleteMapping("/products/{id}")
    public String  deleteproduct(@PathVariable Integer id){
         service.deleteProduct(id);
         return "deleted successfully";
    }
    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable Integer id,@RequestBody Product product){
        return service.updateproduct(id,product);
    }
    @PatchMapping("/products/{id}")
    public Product updateSpecific(@PathVariable Integer id,@RequestBody Product product){
        return service.updateSpecific(id,product);
    }
}

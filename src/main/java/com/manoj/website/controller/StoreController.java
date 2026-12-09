package com.manoj.website.controller;

import com.manoj.website.model.Product;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.manoj.website.service.StoreService;

import java.net.URI;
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
    public ResponseEntity<Product> getProduct(@PathVariable Integer id){
        Product product =service.getProduct(id);
        if(product==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }
    @PostMapping("/products")
    public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product){
       Product saved=service.addProduct(product);
        URI location=URI.create("products"+product.getId());
        return ResponseEntity.created(location).body(product);
    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> products= service.getAllProducts();
        return ResponseEntity.ok(products);
    }
    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void>  deleteproduct(@PathVariable Integer id){
         service.deleteProduct(id);
         return ResponseEntity.noContent().build();
    }
    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Integer id,@RequestBody Product product){
        Product product1=service.updateproduct(id,product);
        if(product1 ==null){
            ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product1);
    }
    @PatchMapping("/products/{id}")
    public ResponseEntity<Product> updateSpecific(@PathVariable Integer id,@RequestBody Product product){
        //Product newProduct= service.updateSpecific(id,product);
        Product old=service.getProduct(id);
        if(old==null){
            return ResponseEntity.notFound().build();
        }
        Product newProduct=service.updateSpecific(id,product);
        return ResponseEntity.ok(newProduct);
    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String query){
        List<Product> products=service.search(query);
        return ResponseEntity.ok(products);
    }
}

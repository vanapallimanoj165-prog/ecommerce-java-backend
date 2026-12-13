package com.manoj.website.controller;

import com.manoj.website.dto.ProductRequestDTO;
import com.manoj.website.dto.ProductResponseDTO;
import com.manoj.website.dto.ProductUpdateDTO;
import com.manoj.website.mapper.ProductMapper;
import com.manoj.website.model.Product;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.manoj.website.service.StoreService;

import java.net.URI;
import java.util.List;
@RestController
public class StoreController {
//    @Autowired
//    private StoreService service;
//    @Autowired
//    private ProductMapper mapper;
    private final StoreService service;
    private final ProductMapper mapper;
    public StoreController(StoreService service,ProductMapper mapper) {
        this.service = service;
        this.mapper=mapper;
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
    public ResponseEntity<ProductResponseDTO> addProduct(@Valid @RequestBody ProductRequestDTO product){
//        Product product1=new Product();
//        product1.setName(product.getName());
//        product1.setQuantity(product.getQuantity());
//        product1.setPrice(product.getPrice());
        Product product1=mapper.toEntityDTO(product);
       Product saved=service.addProduct(product1);
//       ProductResponseDTO newproduct=new ProductResponseDTO();
//       newproduct.setId(saved.getId());
//       newproduct.setName(saved.getName());
//       newproduct.setPrice(saved.getPrice());
//       newproduct.setQuantity(saved.getQuantity());
        ProductResponseDTO newproduct=mapper.toResponseDTO(saved);
        URI location=URI.create("products"+newproduct.getId());
        return ResponseEntity.created(location).body(newproduct);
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
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product1);
    }
    @PatchMapping("/products/{id}")
    public ResponseEntity<ProductResponseDTO> updateSpecific(@PathVariable Integer id,@RequestBody ProductUpdateDTO product){
        //Product newProduct= service.updateSpecific(id,product);

//        Product old=new Product();
//        old.setName(product.getName());
//        old.setPrice(product.getPrice());
//        old.setQuantity(product.getQuantity());
        Product old=mapper.toUpdateEntity(product);
        Product newProduct=service.updateSpecific(id,old);
        if(newProduct==null){
            return ResponseEntity.notFound().build();
        }
//        ProductResponseDTO p=new ProductResponseDTO();
//        p.setId(newProduct.getId());
//        p.setName(newProduct.getName());
//        p.setPrice(newProduct.getPrice());
//        p.setQuantity(newProduct.getQuantity());
        ProductResponseDTO p=mapper.toResponseDTO(newProduct);
        return ResponseEntity.ok(p);
    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String query){
        List<Product> products=service.search(query);
        return ResponseEntity.ok(products);
    }
}
